// Jenkinsfile - 后端 Pipeline ( beichensd/integrat-manage-platform-new)
// 拆分独立 job：只跑 Maven 编译 + jar 部署
// 前端走单独的 integrat-manage-platform-html-new-frontend job

pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '20', artifactNumToKeepStr: '10'))
    }

    parameters {
        choice(name: 'ENVIRONMENT',
               choices: ['none', 'DEV', 'TEST', 'PROD'],
               description: '部署到哪个逻辑环境 (none=只构建不部署)')
        booleanParam(name: 'SKIP_DEPLOY', defaultValue: false,
                     description: '勾选后跳过部署阶段')
    }

    environment {
        // BRANCH_NAME 在 Checkout 阶段通过 sh 注入
        // ARTIFACT_SUFFIX 在 Checkout 阶段脚本里计算
        // 强制走 JDK 8
        JAVA_HOME = '/usr/lib/jvm/java-8-openjdk-amd64'
        MVN = '/opt/maven/bin/mvn'
        MAVEN_OPTS = '-Xmx2g'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                sh 'git rev-parse --short HEAD > .git-commit'
                // 单分支 Pipeline 不会自动注入 BRANCH_NAME；detached HEAD 下 git rev-parse 返回字面量 "HEAD"
                // 用 git plugin 注入的 GIT_BRANCH（格式 origin/develop），剥掉 origin/ 前缀
                script {
                    env.BRANCH_NAME = env.GIT_BRANCH.replaceFirst('^origin/', '')
                    env.ARTIFACT_SUFFIX = "${env.BRANCH_NAME}-${env.BUILD_NUMBER}"
                }
                sh 'echo "后端分支=${BRANCH_NAME}  提交=$(cat .git-commit)  后缀=${ARTIFACT_SUFFIX}"'
            }
        }

        stage('Build Java') {
            when { expression { fileExists('pom.xml') } }
            steps {
                sh '''
                    export JAVA_HOME=${JAVA_HOME}
                    export PATH=${JAVA_HOME}/bin:$PATH
                    java -version
                    ${MVN} -B -V clean package -DskipTests \
                        -Dmaven.javadoc.skip=true \
                        -Dmaven.compiler.source=1.8 \
                        -Dmaven.compiler.target=1.8
                '''
            }
            post {
                success {
                    sh '''
                        # yudao 是多模块项目，主 fat jar 在 yudao-server/target/yudao-server.jar
                        mkdir -p target
                        JAR=$(find . -path '*/target/*-server.jar' -size +50M 2>/dev/null | head -1)
                        if [ -z "$JAR" ]; then
                            # 兜底：找最大的 jar
                            JAR=$(find . -name '*.jar' -path '*/target/*' ! -name '*.original' ! -name '*-SNAPSHOT.jar' -size +50M 2>/dev/null | head -1)
                        fi
                        if [ -n "$JAR" ]; then
                            cp "$JAR" "target/app-${ARTIFACT_SUFFIX}.jar"
                            echo "复制: $JAR -> target/app-${ARTIFACT_SUFFIX}.jar"
                        else
                            echo "WARN: 未找到主 fat jar (>=50M)"
                        fi
                    '''
                    archiveArtifacts artifacts: "target/app-${env.ARTIFACT_SUFFIX}.jar",
                                     fingerprint: true, allowEmptyArchive: true
                }
            }
        }

        stage('Resolve Targets') {
            when { expression { params.SKIP_DEPLOY == false && params.ENVIRONMENT != 'none' } }
            steps {
                script {
                    def cfg = readYaml file: '/var/jenkins_home/config/targets.yaml'
                    def envs = cfg.environments[params.ENVIRONMENT]
                    if (!envs || envs.isEmpty()) {
                        error "未在 targets.yaml 中找到环境: ${params.ENVIRONMENT}"
                    }
                    writeJSON file: 'targets.json', json: envs
                    env.DEPLOY_TARGETS = readFile('targets.json')
                    echo "环境=${params.ENVIRONMENT}  目标数量=${envs.size()}"
                }
            }
        }

        stage('Deploy') {
            when { expression { params.SKIP_DEPLOY == false && params.ENVIRONMENT != 'none' } }
            steps {
                script {
                    // ENV → spring profile 映射(显式)
                    //   PROD         → application-prod.yml  (独立 redis/mysql 密码)
                    //   DEV / TEST    → application-dev.yml
                    //   (none 已由 when 表达式排除)
                    def activeProfile
                    switch (params.ENVIRONMENT) {
                        case 'PROD':
                            activeProfile = 'prod'
                            break
                        case 'DEV':
                        case 'TEST':
                            activeProfile = 'dev'
                            break
                        default:
                            error "未识别的 ENVIRONMENT=${params.ENVIRONMENT},请检查 Jenkinsfile"
                    }
                    echo "ENVIRONMENT=${params.ENVIRONMENT}  →  spring profile=${activeProfile}"
                    def targets = readJSON text: env.DEPLOY_TARGETS
                    targets.each { t ->
                        stage("Deploy to ${t.name}") {
                            def projectDir = "${t.project_base_dir}/${t.project_name}"
                            // ssh-steps 插件 v2.0.92 不支持 credential: 参数，
                            // 必须用 withCredentials 取 user/pass 后构造 remote map
                            withCredentials([usernamePassword(credentialsId: t.ssh_credential_id,
                                                              usernameVariable: 'SSH_USER',
                                                              passwordVariable: 'SSH_PASS')]) {
                                def remote = [
                                    name: t.name,
                                    host: t.host,
                                    port: 22,
                                    user: SSH_USER,
                                    password: SSH_PASS,
                                    allowAnyHosts: true
                                ]
                                sshCommand remote: remote,
                                           command: """
                                               set -e
                                               DEPLOY_DIR=${projectDir}
                                               mkdir -p \${DEPLOY_DIR}/logs
                                               # 安全杀 java 进程：用 pidof java + 比对 /proc/\$pid/cwd
                                               # 绝对不能用 pkill -f —— 会匹到当前 bash 命令行（包含模式字符串），自杀导致 SSH 断连
                                               # 用 cwd 判据比 cmdline 匹中率更高：
                                               # - 老进程 cmdline 是 "java -jar app.jar ..." 不一定含 DEPLOY_DIR，但 cwd 一定是
                                               # - 不依赖 jar 命名，未来重命名也不影响
                                               KILLED=0
                                               for pid in \$(pidof java 2>/dev/null); do
                                                   [ "\$pid" = "\$\$" ] && continue
                                                   [ "\$pid" = "\$PPID" ] && continue
                                                   CWD=\$(readlink /proc/\$pid/cwd 2>/dev/null)
                                                   if [ "\$CWD" = "\${DEPLOY_DIR}" ]; then
                                                       kill -9 "\$pid" 2>/dev/null && KILLED=1 && echo "[kill] java pid=\$pid cwd=\$CWD"
                                                   fi
                                               done
                                               # 兜底：按 8071 端口杀（fuser -k 不会匹自己命令行，安全）
                                               fuser -k 8071/tcp 2>/dev/null && KILLED=1 || true
                                               sleep 3
                                               # 端口必须释放，否则中止
                                               if ss -tln 2>/dev/null | grep -q ':8071 '; then
                                                   echo "ERROR: 8071 端口仍被占用"
                                                   ss -tlnp | grep ':8071' || true
                                                   exit 1
                                               fi
                                               # 备份旧 jar（保留最近 5 个）
                                               if [ -f \${DEPLOY_DIR}/app.jar ]; then
                                                   mv \${DEPLOY_DIR}/app.jar \${DEPLOY_DIR}/app.jar.bak.\$(date +%Y%m%d_%H%M%S)
                                               fi
                                               ls -1t \${DEPLOY_DIR}/app.jar.bak.* 2>/dev/null | tail -n +6 | xargs -r rm -f
                                               echo "[deploy] ${t.name} 准备就绪，端口 8071 已释放"
                                           """
                                sshPut remote: remote,
                                        from: "target/app-${env.ARTIFACT_SUFFIX}.jar",
                                        into: "${projectDir}/app.jar"
                                sshCommand remote: remote,
                                           command: """
                                               set -e
                                               DEPLOY_DIR=${projectDir}
                                               cd \${DEPLOY_DIR}
                                               # 清空 runtime.log，避免旧错误干扰
                                               : > logs/runtime.log
                                               # 后台启动 java
                                               nohup java -jar app.jar --spring.profiles.active=${activeProfile} \\
                                                 > logs/runtime.log 2>&1 &
                                               JAVA_PID=\$!
                                               echo "[deploy] ${t.name} 启动 java PID=\$JAVA_PID"
                                               # 等 Spring Boot 就绪（最多 60s，每 2s 探一次）
                                               # yudao 标准 context-path 是 /admin-api，做 fallback 以防 context-path 不同
                                               HEALTHY=0
                                               START_TS=\$(date +%s)
                                               for i in \$(seq 1 30); do
                                                   # 进程死了就提前 break
                                                   if ! kill -0 \$JAVA_PID 2>/dev/null; then
                                                       echo "ERROR: java 进程已退出"
                                                       break
                                                   fi
                                                   # 健康检查（依次试 context-path）
                                                   for path in "/admin-api/actuator/health" "/actuator/health" "/admin/actuator/health"; do
                                                       if curl -sf -m 2 "http://127.0.0.1:8071\${path}" > /dev/null 2>&1; then
                                                           HEALTHY=1
                                                           ELAPSED=\$((\$(date +%s) - START_TS))
                                                           echo "[deploy] ${t.name} 服务就绪（\${ELAPSED}s，\${path}）"
                                                           break 2
                                                       fi
                                                   done
                                                   sleep 2
                                               done
                                               if [ \$HEALTHY -ne 1 ]; then
                                                   echo "ERROR: 服务 60s 内未就绪"
                                                   echo "--- runtime.log 最后 80 行 ---"
                                                   tail -80 logs/runtime.log
                                                   if grep -Eq "APPLICATION FAILED TO START|PortInUseException|Web server failed to start" logs/runtime.log; then
                                                       echo "ERROR: Spring Boot 启动失败（端口冲突或其他）"
                                                   fi
                                                   exit 1
                                               fi
                                               ps -eo pid,etime,cmd | grep "java.*\${DEPLOY_DIR}/.*\\.jar" | grep -v grep | head -3
                                           """
                            }
                        }
                    }
                }
            }
        }
    }

    post {
        success { echo "后端构建成功  分支=${env.BRANCH_NAME}  环境=${params.ENVIRONMENT}" }
        failure { echo "后端构建失败" }
        always  { cleanWs() }
    }
}
