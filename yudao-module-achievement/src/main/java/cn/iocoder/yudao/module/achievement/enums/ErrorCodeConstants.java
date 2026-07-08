package cn.iocoder.yudao.module.achievement.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode PROJECT_NOT_EXIST = new ErrorCode(10001, "项目启动信息不存在");
    ErrorCode PROJECT_NOT_PASSED = new ErrorCode(10002, "项目未被审批通过");
    ErrorCode PROJECT_ID_CONFLICT = new ErrorCode(10006, "项目ID不一致");

    ErrorCode PROJECT_TREE_NOT_EXISTS = new ErrorCode(10021, "项目文件节点不存在");
    ErrorCode PROJECT_TREE_HAS_CHILDREN = new ErrorCode(10022, "节点有子节点存在，不能删除");
    ErrorCode PROJECT_TREE_NAME_DUPLICATE = new ErrorCode(10023, "同一级的节点名不能重复");
    ErrorCode PROJECT_TREE_PARENT_ERROR = new ErrorCode(10024, "不能设置自己为父节点");
    ErrorCode PROJECT_TREE_PARENT_NOT_EXITS = new ErrorCode(10025, "父节点不存在");
    ErrorCode PROJECT_TREE_PARENT_IS_CHILD = new ErrorCode(10026, "父节点直接或间接成为了子节点");
    ErrorCode PROJECT_TREE_LEVEL_TOO_MUCH = new ErrorCode(10027, "节点层数不能超过{}级");
    ErrorCode PROJECT_TREE_NODE_DUPLICATED = new ErrorCode(10028, "树结构中存在重复的节点");
    ErrorCode PROJECT_TREE_HAS_FILES = new ErrorCode(10029, "节点有文件存在，不能删除");
    ErrorCode TEMPLATE_NODE_CANT_DELETED = new ErrorCode(10030, "模板节点不允许删除");
    ErrorCode PROJECT_NODE_CANT_DELETED = new ErrorCode(10031, "项目节点不允许删除");
    ErrorCode PROJECT_ID_AND_CATEGORY_BOTH_EMPTY = new ErrorCode(10032, "项目id和项目类型不能同时为空");
    ErrorCode INIT_PROJECT_TREE_ERROR = new ErrorCode(10033, "初始话项目目录树时失败: {}");
    ErrorCode PROJECT_ID_REQUITED = new ErrorCode(10034, "项目id不能为空");
    ErrorCode TEMPLATE_NODE_CANT_MODIFY = new ErrorCode(10035, "模板节点不能修改");
    ErrorCode PROJECT_ID_REQUIRED = new ErrorCode(10036, "项目ID不能为空");

    ErrorCode PROJECT_FILE_NOT_EXISTS = new ErrorCode(10100, "项目文件不存在");
    ErrorCode PROJECT_FILE_STORAGE_YEAR_INVALID = new ErrorCode(10101, "保管期限为固定时，年份不能小于{}");
    ErrorCode PROJECT_FILE_PROJECT_ID_CANT_MODIFY = new ErrorCode(10102, "文件所属项目不能修改");
    ErrorCode PROJECT_FILE_TREE_TYPE_CANT_MODIFY = new ErrorCode(10103, "文件所属目录类型不能修改");
    ErrorCode PROJECT_FILE_UPLOAD_MEDIAL_COPY_NODE_FAIL = new ErrorCode(10104, "同时上传影像资料时复制节点失败");

    ErrorCode ACHIEVEMENT_REVIEW_NOT_EXISTS = new ErrorCode(10201, "成果审查不存在");
    ErrorCode CANT_REVISE_FILE = new ErrorCode(10202, "当前状态是 {} , 不能上传成果文件修改稿");
    ErrorCode REVISED_FILE_NOT_EXISTS = new ErrorCode(10203, "修改稿【{}】对应的源文件不存在！");
    ErrorCode ACHIEVEMENT_REVIEW_BY_PROCESS_INSTANCE_ID_NOT_EXIST = new ErrorCode(10204, "流程实例({})对应的成果审查不存在！");
    ErrorCode ACHIEVEMENT_REVISE_WAIT_SUBMIT_NOT_EXIST = new ErrorCode(10205, "成果审查对应的文件修改记录不存在！");
    ErrorCode ACHIEVEMENT_NO_FILE = new ErrorCode(10206, "成果审查没有上传成果附件");
    ErrorCode ACHIEVEMENT_CANT_RESTART = new ErrorCode(10207, "当前状态是【{}】, 不能重新发起");

    ErrorCode ACHIEVEMENT_CONSULT_NOT_EXISTS = new ErrorCode(10301, "技术咨询不存在");
    ErrorCode CONSULT_NO_FILE = new ErrorCode(10302, "技术咨询没有上传成果附件");

    ErrorCode ACHIEVEMENT_SEAL_NOT_EXISTS = new ErrorCode(10501, "用印申请不存在");
    ErrorCode SEAL_FILE_NOT_EXISTS = new ErrorCode(10502, "申请用印的文件(id={})不存在");
    ErrorCode SEAL_FILE_NOT_BELONG_PROJECT = new ErrorCode(10503, "申请用印的文件({})不属于当前项目");
    ErrorCode SEAL_FILE_NOT_APPROVED = new ErrorCode(10504, "申请用印的文件({})尚未审核通过");
    ErrorCode SEAL_FILE_APPLIED = new ErrorCode(10505, "文件({})已经申请用印");
    ErrorCode CANT_UPLOAD_SEALED_FILE  = new ErrorCode(10506, "当前状态是【{}】,不能上传盖章件");

    ErrorCode PROCESS_STATUS_UNKNOWN = new ErrorCode(10900, "未知的流程状态：{}，请与系统管理员联系");
    ErrorCode PROCESS_INVALID_END_STATUS = new ErrorCode(10901, "错误的流程结束状态：{}，请与系统管理员联系");
    ErrorCode PROCESS_RELATED_BUSINESS_NOT_EXISTED = new ErrorCode(10902, "流程对应的 {} 不存在，请与系统管理员联系");
    ErrorCode CANT_EDIT_OR_SUBMIT = new ErrorCode(10903, "当前状态是【{}】, 不能修改或发起流程");
    ErrorCode PROCESS_RETURN_TASK_ILLEGAL = new ErrorCode(10904, "退回状态的任务数异常");
    ErrorCode RETURN_STARTER_TASK_NOT_FOUND = new ErrorCode(10905, "流程异常：回退发起人任务未找到(taskInstanceId = {})，请与系统管理员联系！");
    ErrorCode RETURN_STARTER_PREVIOUS_TASK_NOT_FOUND = new ErrorCode(10906, "流程异常：回退发起人前一个任务未找到(processInstanceId = {})，请与系统管理员联系！");
    ErrorCode CANT_DELETE = new ErrorCode(10907, "当前状态是【{}】, 不能删除");
    ErrorCode PROCESS_STARTED = new ErrorCode(10908, "流程已经发起或结束, 不能再次提交发起");
}
