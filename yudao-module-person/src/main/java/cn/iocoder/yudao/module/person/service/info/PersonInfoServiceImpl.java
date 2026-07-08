package cn.iocoder.yudao.module.person.service.info;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.collection.CollectionUtils;
import cn.iocoder.yudao.framework.common.util.collection.MapUtils;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.annotation.DataPermission;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import cn.iocoder.yudao.module.infra.dal.dataobject.config.ConfigDO;
import cn.iocoder.yudao.module.infra.dal.dataobject.file.FileDO;
import cn.iocoder.yudao.module.infra.dal.mysql.config.ConfigMapper;
import cn.iocoder.yudao.module.infra.service.file.FileService;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.*;
import cn.iocoder.yudao.module.person.dal.dataobject.info.*;
import cn.iocoder.yudao.module.person.dal.mysql.info.*;
import cn.iocoder.yudao.module.system.controller.admin.user.vo.user.UserSaveReqVO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.PostDO;
import cn.iocoder.yudao.module.system.dal.mysql.dept.PostMapper;
import cn.iocoder.yudao.module.system.service.dept.DeptService;
import cn.iocoder.yudao.module.system.service.user.AdminUserService;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.framework.common.util.collection.CollectionUtils.convertSet;
import static cn.iocoder.yudao.module.person.enums.ErrorCodeConstants.INFO_NOT_EXISTS;

/**
 * 人员信息 Service 实现类
 *
 * @author xu
 */
@Service
@Validated
public class PersonInfoServiceImpl implements PersonInfoService {

    @Resource
    private PersonInfoMapper infoMapper;
    @Resource
    private PersonInfoEducationMapper educationMapper;
    @Resource
    private PersonInfoCertificateMapper certificateMapper;
    @Resource
    private PersonInfoAwardMapper awardMapper;
    @Resource
    private PersonInfoProfessionalTitleMapper professionalTitleMapper;
    @Resource
    private PersonInfoContractMapper contractMapper;
    @Resource
    private FileService fileService;
    @Resource
    private DeptService deptService;
    @Resource
    private PostMapper postMapper;
    @Resource
    private AdminUserService adminUserService;
    @Resource
    private ConfigMapper configMapper;
    @Resource
    private PersonInfoPaperMapper paperMapper;
    @Resource
    private PersonInfoPerformanceMapper performanceMapper;
    @Resource
    private JdbcTemplate jdbcTemplate;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createInfo(PersonInfoSaveReqVO createReqVO) {
        // 插入
        PersonInfoDO info = BeanUtils.toBean(createReqVO, PersonInfoDO.class);
        info.setId(IdUtil.getSnowflakeNextId());
        infoMapper.insert(info);
        createReqVO.setId(info.getId());
        // 学习经历
        saveEducation(createReqVO);
        // 职业资格/注册相关证书
        saveCertificate(createReqVO);
        // 奖项
        saveAward(createReqVO);
        // 职称
        saveProfessionalTitle(createReqVO);
        // 合同信息
        saveContract(createReqVO);
        // 个人业绩
        savePerformance(createReqVO);
        // 论文信息
        savePaper(createReqVO);
        saveUserData(createReqVO, info);

        // 返回
        return info.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    public void saveUserData(PersonInfoSaveReqVO createReqVO, PersonInfoDO info) {
        // 双方数据架构同步
        UserSaveReqVO userSaveReqVO = new UserSaveReqVO();
        userSaveReqVO.setId(info.getId());
        userSaveReqVO.setUsername(info.getName());
        userSaveReqVO.setNickname(info.getName());
        userSaveReqVO.setDeptId(info.getDeptId());
        // 2.2 插入关联岗位
        if (CollectionUtil.isNotEmpty(createReqVO.getPostIds())) {
            userSaveReqVO.setPostIds(createReqVO.getPostIds());
        }
        userSaveReqVO.setEmail(info.getEmail());
        userSaveReqVO.setMobile(info.getMobile());
        userSaveReqVO.setSex(info.getSex());
        ConfigDO configDO = configMapper.selectByKey("system.user.init-password");
        if (configDO == null) {
            userSaveReqVO.setPassword(null);
        } else {
            userSaveReqVO.setPassword(configDO.getValue());
        }


        adminUserService.createUser(userSaveReqVO);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateInfo(PersonInfoSaveReqVO updateReqVO) {
        // 校验存在
        validateInfoExists(updateReqVO.getId());
        // 更新
        PersonInfoDO updateObj = BeanUtils.toBean(updateReqVO, PersonInfoDO.class);
        infoMapper.updateById(updateObj);
        // 学习经历
        saveEducation(updateReqVO);
        // 职业资格/注册相关证书
        saveCertificate(updateReqVO);
        // 奖项
        saveAward(updateReqVO);
        // 职称
        saveProfessionalTitle(updateReqVO);
        // 合同信息
        saveContract(updateReqVO);
        // 个人业绩
        savePerformance(updateReqVO);
        // 论文信息
        savePaper(updateReqVO);

        // 同步用户表信息
        editUserData(updateReqVO, updateObj);
    }

    @Transactional(rollbackFor = Exception.class)
    public void editUserData(PersonInfoSaveReqVO updateReqVO, PersonInfoDO info) {
        // 双方数据架构同步
        // 用户昵称状态可修改，同步信息为部门手机号岗位
        UserSaveReqVO userSaveReqVO = new UserSaveReqVO();
        userSaveReqVO.setId(info.getId());
        userSaveReqVO.setUsername(info.getName());
        userSaveReqVO.setNickname(info.getName());
        userSaveReqVO.setDeptId(info.getDeptId());

        // 2.2 插入关联岗位
        if (CollectionUtil.isNotEmpty(updateReqVO.getPostIds())) {
            userSaveReqVO.setPostIds(updateReqVO.getPostIds());
        }
        userSaveReqVO.setEmail(info.getEmail());
        userSaveReqVO.setSex(info.getSex());
        userSaveReqVO.setMobile(info.getMobile());

        adminUserService.updateUser(userSaveReqVO);
    }

    /**
     * 保存学习经历
     *
     * @param vo
     */
    @Transactional(rollbackFor = Exception.class)
    public void saveEducation(PersonInfoSaveReqVO vo) {
        Long personId = vo.getId();
        // 删除相关信息
        educationMapper.deleteByPersonId(personId);
        List<PersonInfoEducationSaveReqVO> educationList = vo.getEducationList();
        if (CollUtil.isNotEmpty(educationList)) {
            educationList.forEach(po -> po.setPersonId(personId));
            educationMapper.insertBatch(BeanUtils.toBean(educationList, PersonInfoEducationDO.class));
        }
    }

    /**
     * 保存职业资格/注册相关证书
     *
     * @param vo
     */
    @Transactional(rollbackFor = Exception.class)
    public void saveCertificate(PersonInfoSaveReqVO vo) {
        Long personId = vo.getId();
        // 删除相关信息
        certificateMapper.deleteByPersonId(personId);
        List<PersonInfoCertificateSaveReqVO> certificateList = vo.getCertificateList();
        if (CollUtil.isNotEmpty(certificateList)) {
            certificateList.forEach(po -> po.setPersonId(personId));
            certificateMapper.insertBatch(BeanUtils.toBean(certificateList, PersonInfoCertificateDO.class));
        }
    }

    /**
     * 保存奖项
     *
     * @param vo
     */
    @Transactional(rollbackFor = Exception.class)
    public void saveAward(PersonInfoSaveReqVO vo) {
        Long personId = vo.getId();
        // 删除相关信息
        awardMapper.deleteByPersonId(personId);
        List<PersonInfoAwardSaveReqVO> awardList = vo.getAwardList();
        if (CollUtil.isNotEmpty(awardList)) {
            awardList.forEach(po -> po.setPersonId(personId));
            awardMapper.insertBatch(BeanUtils.toBean(awardList, PersonInfoAwardDO.class));
        }
    }

    /**
     * 保存职称
     *
     * @param vo
     */
    @Transactional(rollbackFor = Exception.class)
    public void saveProfessionalTitle(PersonInfoSaveReqVO vo) {
        Long personId = vo.getId();
        // 删除相关信息
        professionalTitleMapper.deleteByPersonId(personId);
        List<PersonInfoProfessionalTitleSaveReqVO> professionalTitleList = vo.getProfessionalTitleList();
        if (CollUtil.isNotEmpty(professionalTitleList)) {
            professionalTitleList.forEach(po -> po.setPersonId(personId));
            professionalTitleMapper.insertBatch(BeanUtils.toBean(professionalTitleList, PersonInfoProfessionalTitleDO.class));
        }
    }

    /**
     * 保存个人业绩
     *
     * @param vo
     */
    @Transactional(rollbackFor = Exception.class)
    public void savePerformance(PersonInfoSaveReqVO vo) {
        Long personId = vo.getId();
        // 删除个人业绩
        performanceMapper.deleteByPersonId(personId);
        List<PersonInfoPerformanceSaveReqVO> performanceList = vo.getPerformanceList();
        if (CollUtil.isNotEmpty(performanceList)) {
            performanceList.forEach(po -> po.setPersonId(personId));
            performanceMapper.insertBatch(BeanUtils.toBean(performanceList, PersonInfoPerformanceDO.class));
        }
    }

    /**
     * 保存论文信息
     *
     * @param vo
     */
    @Transactional(rollbackFor = Exception.class)
    public void savePaper(PersonInfoSaveReqVO vo) {
        Long personId = vo.getId();
        // 删除论文信息
        paperMapper.deleteByPersonId(personId);
        List<PersonInfoPaperSaveReqVO> paperList = vo.getPaperList();
        if (CollUtil.isNotEmpty(paperList)) {
            paperList.forEach(po -> po.setPersonId(personId));
            paperMapper.insertBatch(BeanUtils.toBean(paperList, PersonInfoPaperDO.class));
        }
    }

    /**
     * 保存合同信息
     *
     * @param vo
     */
    @Transactional(rollbackFor = Exception.class)
    public void saveContract(PersonInfoSaveReqVO vo) {
        Long personId = vo.getId();
        // 删除相关信息
        contractMapper.deleteByPersonId(personId);
        List<PersonInfoContractSaveReqVO> contractList = vo.getContractList();
        if (CollUtil.isNotEmpty(contractList)) {
            contractList.forEach(po -> po.setPersonId(personId));
            contractMapper.insertBatch(BeanUtils.toBean(contractList, PersonInfoContractDO.class));
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteInfo(Long id) {
        // 校验存在
        validateInfoExists(id);
        // 删除
        infoMapper.deleteById(id);
        adminUserService.deleteUser(id);
    }

    @Override
    public void deleteInfoListByIds(List<Long> ids) {
        // 删除
        infoMapper.deleteByIds(ids);
    }


    private void validateInfoExists(Long id) {
        if (infoMapper.selectById(id) == null) {
            throw exception(INFO_NOT_EXISTS);
        }
    }

    @Override
    public PersonInfoRespVO getInfo(Long id) {

        // TODO:数据架构不同步，xu管理员登录会报错,在人员表信息中不存在
        PersonInfoDO info = infoMapper.selectById(id);
        PersonInfoRespVO respVO = BeanUtils.toBean(info, PersonInfoRespVO.class);
        // 拼接附件
        if (info.getIdCardFileIds() != null) {
            respVO.setIdCardFileList(fileService.getFiles(JSON.parseArray(info.getIdCardFileIds())));
        }
        if (info.getPhysicalCheckFileIds() != null) {
            respVO.setPhysicalCheckFileList(fileService.getFiles(JSON.parseArray(info.getPhysicalCheckFileIds())));
        }
        if (info.getResumeFileIds() != null) {
            respVO.setResumeFileList(fileService.getFiles(JSON.parseArray(info.getResumeFileIds())));
        }
        if (info.getEmployeeCvFileIds() != null) {
            respVO.setEmployeeCvFileList(fileService.getFiles(JSON.parseArray(info.getEmployeeCvFileIds())));
        }
        if (info.getBaseOtherFileIds() != null) {
            respVO.setBaseOtherFileList(fileService.getFiles(JSON.parseArray(info.getBaseOtherFileIds())));
        }
        if (info.getJobOtherFileIds() != null) {
            respVO.setJobOtherFileList(fileService.getFiles(JSON.parseArray(info.getJobOtherFileIds())));
        }
        if (info.getSignFileId() != null) {
            respVO.setSignFile(BeanUtils.toBean(fileService.getFile(info.getSignFileId()), FileRespVO.class));
        }
        if (info.getSignFileId() != null) {
            respVO.setSignFile(BeanUtils.toBean(fileService.getFile(info.getSignFileId()), FileRespVO.class));
        }
        // 学习经历
        List<PersonInfoEducationDO> educationList = educationMapper.selectList(PersonInfoEducationDO::getPersonId, id);
        respVO.setEducationList(BeanUtils.toBean(educationList, PersonInfoEducationRespVO.class));
        if (CollUtil.isNotEmpty(respVO.getEducationList())) {
            respVO.getEducationList().forEach(po -> {
                po.setDegreeFileList(fileService.getFiles(po.getDegreeFileIds()));
                po.setEducationFileList(fileService.getFiles(po.getEducationFileIds()));
            });
        }
        // 职业资格/注册相关证书
        List<PersonInfoCertificateDO> certificateList = certificateMapper.selectList(PersonInfoCertificateDO::getPersonId, id);
        respVO.setCertificateList(BeanUtils.toBean(certificateList, PersonInfoCertificateRespVO.class));
        if (CollUtil.isNotEmpty(respVO.getCertificateList())) {
            respVO.getCertificateList().forEach(po -> {
                po.setCertificateFileList(fileService.getFiles(po.getCertificateFileIds()));
            });
        }
        // 奖项
        List<PersonInfoAwardDO> awardList = awardMapper.selectList(PersonInfoAwardDO::getPersonId, id);
        respVO.setAwardList(BeanUtils.toBean(awardList, PersonInfoAwardRespVO.class));
        if (CollUtil.isNotEmpty(respVO.getAwardList())) {
            respVO.getAwardList().forEach(po -> {
                po.setAwardFileList(fileService.getFiles(po.getAwardFileIds()));
            });
        }
        // 职称
        List<PersonInfoProfessionalTitleDO> professionalTitleList = professionalTitleMapper.selectList(PersonInfoProfessionalTitleDO::getPersonId, id);
        respVO.setProfessionalTitleList(BeanUtils.toBean(professionalTitleList, PersonInfoProfessionalTitleRespVO.class));
        if (CollUtil.isNotEmpty(respVO.getProfessionalTitleList())) {
            respVO.getProfessionalTitleList().forEach(po -> {
                po.setTitleFileList(fileService.getFiles(po.getTitleFileIds()));
            });
        }
        // 合同信息
        List<PersonInfoContractDO> contractList = contractMapper.selectList(PersonInfoContractDO::getPersonId, id);
        respVO.setContractList(BeanUtils.toBean(contractList, PersonInfoContractRespVO.class));

        // 个人业绩
        List<PersonInfoPerformanceDO> performanceList = performanceMapper.selectList(PersonInfoPerformanceDO::getPersonId, id);
        respVO.setPerformanceList(BeanUtils.toBean(performanceList, PersonInfoPerformanceRespVO.class));
        if (CollUtil.isNotEmpty(respVO.getPerformanceList())) {
            respVO.getPerformanceList().forEach(po -> {
                po.setPerformanceFileList(fileService.getFiles(po.getPerformanceFileIds()));
            });
        }
        // 论文信息
        List<PersonInfoPaperDO> paperList = paperMapper.selectList(PersonInfoPaperDO::getPersonId, id);
        respVO.setPaperList(BeanUtils.toBean(paperList, PersonInfoPaperRespVO.class));
        return respVO;
    }

    @Override
    public PageResult<PersonInfoRespVO> getInfoPage(PersonInfoPageReqVO pageReqVO) {
        PageResult<PersonInfoDO> list = infoMapper.selectPage(pageReqVO, getDeptCondition(pageReqVO.getDeptId()));
        return BeanUtils.toBean(list, PersonInfoRespVO.class);
    }

    @Override
    public List<PersonInfoDO> selectByIds(List<Long> ids) {
        if (CollUtil.isNotEmpty(ids)) {
            return infoMapper.selectByIds(ids);
        }
        return Collections.emptyList();
    }

    @Override
    public List<PersonInfoRespVO> getSimpleInfoList() {
        // 1. 查询所有人员基本信息
        List<PersonInfoDO> list = infoMapper.selectList(new cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX<PersonInfoDO>()
                .eq(PersonInfoDO::getDeleted, false));

        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }

        // 2. 获取所有人员ID
        List<Long> personIds = CollectionUtils.convertList(list, PersonInfoDO::getId);

        // 3. 批量查询部门信息
        Map<Long, DeptDO> deptMap = deptService.getDeptMap(CollectionUtils.convertList(list, PersonInfoDO::getDeptId));

        // 4. 批量查询证书信息
        List<PersonInfoCertificateDO> certificateList = certificateMapper.selectList(
                new cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX<PersonInfoCertificateDO>()
                        .in(PersonInfoCertificateDO::getPersonId, personIds));
        Map<Long, List<PersonInfoCertificateDO>> certificateMap = certificateList.stream()
                .collect(Collectors.groupingBy(PersonInfoCertificateDO::getPersonId));

        // 5. 批量查询职称信息
        List<PersonInfoProfessionalTitleDO> titleList = professionalTitleMapper.selectList(
                new cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX<PersonInfoProfessionalTitleDO>()
                        .in(PersonInfoProfessionalTitleDO::getPersonId, personIds));
        Map<Long, List<PersonInfoProfessionalTitleDO>> titleMap = titleList.stream()
                .collect(Collectors.groupingBy(PersonInfoProfessionalTitleDO::getPersonId));

        // 6. 组装结果
        return CollectionUtils.convertList(list, info -> {
            PersonInfoRespVO respVO = BeanUtils.toBean(info, PersonInfoRespVO.class);
            MapUtils.findAndThen(deptMap, info.getDeptId(), dept -> respVO.setDeptName(dept.getName()));

            // 设置证书列表
            List<PersonInfoCertificateDO> certs = certificateMap.get(info.getId());
            if (CollUtil.isNotEmpty(certs)) {
                respVO.setCertificateList(BeanUtils.toBean(certs, PersonInfoCertificateRespVO.class));
            }

            // 设置职称列表
            List<PersonInfoProfessionalTitleDO> titles = titleMap.get(info.getId());
            if (CollUtil.isNotEmpty(titles)) {
                respVO.setProfessionalTitleList(BeanUtils.toBean(titles, PersonInfoProfessionalTitleRespVO.class));
            }

            return respVO;
        });
    }

    @Override
    @DataPermission(enable = false)
    public List<PersonInfoRespVO> getApproverInfoList() {
        return getSimpleInfoList();
    }

    /**
     * 获得部门条件：查询指定部门的子部门编号们，包括自身
     *
     * @param deptId 部门编号
     * @return 部门编号集合
     */
    private Set<Long> getDeptCondition(Long deptId) {
        if (deptId == null) {
            return Collections.emptySet();
        }
        Set<Long> deptIds = convertSet(deptService.getChildDeptList(deptId), DeptDO::getId);
        deptIds.add(deptId); // 包括自身
        return deptIds;
    }


    @Override
    public Map<Long, String> findUrlListByIds(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return Collections.emptyMap();
        }

        // 1. 用 JdbcTemplate 原生 SQL 查询，彻底绕开 MyBatis-Plus @TableLogic / JRebel Mapper 代理问题
        String sql = "SELECT id, sign_file_id FROM person_info WHERE id IN ("
                + String.join(",", Collections.nCopies(ids.size(), "?")) + ") AND sign_file_id IS NOT NULL";
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(sql, ids.toArray());

        if (CollUtil.isEmpty(rows)) {
            return Collections.emptyMap();
        }

        // 2. 逐个通过 fileService.getFile(Long) 获取签名 URL
        Map<Long, String> result = new HashMap<>(rows.size());
        for (Map<String, Object> row : rows) {
            Long userId = row.get("id") instanceof Number ? ((Number) row.get("id")).longValue() : null;
            Long signFileId = row.get("sign_file_id") instanceof Number ? ((Number) row.get("sign_file_id")).longValue() : null;
            if (userId == null || signFileId == null) continue;
            try {
                FileDO file = fileService.getFile(signFileId);
                if (file != null && StrUtil.isNotBlank(file.getUrl())) {
                    result.put(userId, file.getUrl());
                }
            } catch (Exception ignored) {
            }
        }
        return result;
    }

    @Override
    public String getPersonInfoByPositionName(String positionName) {
        // 1) 用岗位名去 system_post 拿岗位 id
        PostDO post = postMapper.selectByName(positionName);
        if (post == null) {
            return null;
        }
        // 2) 用岗位 id 去 person_info.post_ids（JSON 数组，例如 [1,2]）匹配，取姓名
        //    注意：post_ids 存的是 number 数组 [1,2]，JSON 类型比较是严格区分 number/string 的。
        //    必须用 CAST(? AS JSON) 把 postId 转成 number 类型的 JSON 才能匹配，
        //    如果用 JSON_QUOTE(?) 会得到 string "1"，跟 number 1 不等，匹配失败。
        // 3) 业务上同岗位可能匹配多个人（正职 + 副职 / 历史数据），
        //    约定取 id 最小的那条（最早创建 = 默认正职）。
        //    如需调整取人规则（最新 / 启用的 / 行政级别最高的），找业务确认后改这里。
        LambdaQueryWrapperX<PersonInfoDO> queryWrapperX = new LambdaQueryWrapperX<>();
        queryWrapperX.select(PersonInfoDO::getName);
        queryWrapperX.apply("JSON_CONTAINS(post_ids, CAST({0} AS JSON))", post.getId());
        queryWrapperX.orderByAsc(PersonInfoDO::getId);
        queryWrapperX.last("LIMIT 1");
        PersonInfoDO personInfoDO = infoMapper.selectOne(queryWrapperX);
        return personInfoDO == null ? null : personInfoDO.getName();
    }
}
