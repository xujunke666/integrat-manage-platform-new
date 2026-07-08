package cn.iocoder.yudao.module.person.dal.mysql.info;

import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoAwardDO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoCertificateDO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoDO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoProfessionalTitleDO;
import cn.iocoder.yudao.module.system.dal.dataobject.dept.DeptDO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import cn.iocoder.yudao.module.person.controller.admin.info.vo.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 人员信息 Mapper
 * @author xu
 */
@Mapper
public interface PersonInfoMapper extends BaseMapperX<PersonInfoDO> {

    default PageResult<PersonInfoDO> selectPage(PersonInfoPageReqVO reqVO,Collection<Long>deptIds) {
        MPJLambdaWrapperX<PersonInfoDO> lambdaWrapperX = new MPJLambdaWrapperX<>();
        lambdaWrapperX.selectAll(PersonInfoDO.class)
                .select("(SELECT education_level FROM person_info_education WHERE person_id = t.id  AND education_level IS NOT NULL ORDER BY graduation_date DESC LIMIT 1) education_level")
                .select("(SELECT contract_end_date FROM person_info_contract WHERE person_id = t.id  AND contract_end_date IS NOT NULL ORDER BY contract_end_date DESC LIMIT 1) contract_end_date")
                .select("GROUP_CONCAT(CONCAT(t2.award_type,'-',t2.award_name)) awards")
                .select("GROUP_CONCAT(CONCAT(t3.title_level,'-',t3.title)) titles")
                .select("GROUP_CONCAT(CONCAT(t4.certificate_type,'-',t4.certificate_name)) certificates")
                .selectAs(DeptDO::getName, PersonInfoDO::getDeptName)
                .leftJoin(DeptDO.class, DeptDO::getId, PersonInfoDO::getDeptId)
                .leftJoin(PersonInfoAwardDO.class,on -> on.eq(PersonInfoAwardDO::getPersonId,PersonInfoDO::getId).ne(PersonInfoAwardDO::getAwardType,"").isNotNull(PersonInfoAwardDO::getAwardType))
                .leftJoin(PersonInfoProfessionalTitleDO.class,on -> on.eq(PersonInfoProfessionalTitleDO::getPersonId,PersonInfoDO::getId).ne(PersonInfoProfessionalTitleDO::getTitleLevel,"").isNotNull(PersonInfoProfessionalTitleDO::getTitleLevel))
                .leftJoin(PersonInfoCertificateDO.class,on -> on.eq(PersonInfoCertificateDO::getPersonId,PersonInfoDO::getId).ne(PersonInfoCertificateDO::getCertificateType,"").isNotNull(PersonInfoCertificateDO::getCertificateType));
        if (reqVO.getExcludeIds()!=null && reqVO.getExcludeIds().length > 0){
            lambdaWrapperX.notIn(PersonInfoDO::getId,reqVO.getExcludeIds());
        }
        lambdaWrapperX.likeIfPresent(PersonInfoDO::getName, reqVO.getName())
                .likeIfPresent(PersonInfoDO::getMobile, reqVO.getMobile())
                .betweenIfPresent(PersonInfoDO::getJoinCompanyDate, reqVO.getJoinCompanyDate())
                .inIfPresent(PersonInfoDO::getDeptId, deptIds)
                .inIfPresent(PersonInfoDO::getPoliticalStatus, reqVO.getPoliticalStatus())
                .inIfPresent(PersonInfoDO::getJobLevel, reqVO.getJobLevel())
                .inIfPresent(PersonInfoProfessionalTitleDO::getTitleLevel, reqVO.getProfessionalTitle())
                .inIfPresent(PersonInfoAwardDO::getAwardType,reqVO.getAwardType())
                .inIfPresent(PersonInfoCertificateDO::getCertificateType,reqVO.getCertificateType())
                .groupBy(PersonInfoDO::getId)
                .orderByDesc(PersonInfoDO::getId);
        return selectJoinPage(reqVO,PersonInfoDO.class,lambdaWrapperX);
    }

    default List<PersonInfoDO> selectByIds(List<Long> ids){
        MPJLambdaWrapperX<PersonInfoDO> lambdaWrapperX = new MPJLambdaWrapperX<>();
        lambdaWrapperX.selectAll(PersonInfoDO.class)
                .select("(SELECT education_level FROM person_info_education WHERE person_id = t.id  AND education_level IS NOT NULL ORDER BY graduation_date DESC LIMIT 1) education_level")
                .select("(SELECT contract_end_date FROM person_info_contract WHERE person_id = t.id  AND contract_end_date IS NOT NULL ORDER BY contract_end_date DESC LIMIT 1) contract_end_date")
                .select("GROUP_CONCAT(CONCAT(t2.award_type,'-',t2.award_name)) awards")
                .select("GROUP_CONCAT(CONCAT(t3.title_level,'-',t3.title)) titles")
                .select("GROUP_CONCAT(CONCAT(t4.certificate_type,'-',t4.certificate_name)) certificates")
                .selectAs(DeptDO::getName, PersonInfoDO::getDeptName)
                .leftJoin(DeptDO.class, DeptDO::getId, PersonInfoDO::getDeptId)
                .leftJoin(PersonInfoAwardDO.class,on -> on.eq(PersonInfoAwardDO::getPersonId,PersonInfoDO::getId).ne(PersonInfoAwardDO::getAwardType,"").isNotNull(PersonInfoAwardDO::getAwardType))
                .leftJoin(PersonInfoProfessionalTitleDO.class,on -> on.eq(PersonInfoProfessionalTitleDO::getPersonId,PersonInfoDO::getId).ne(PersonInfoProfessionalTitleDO::getTitleLevel,"").isNotNull(PersonInfoProfessionalTitleDO::getTitleLevel))
                .leftJoin(PersonInfoCertificateDO.class,on -> on.eq(PersonInfoCertificateDO::getPersonId,PersonInfoDO::getId).ne(PersonInfoCertificateDO::getCertificateType,"").isNotNull(PersonInfoCertificateDO::getCertificateType));
        lambdaWrapperX.inIfPresent(PersonInfoDO::getId,ids)
                .groupBy(PersonInfoDO::getId)
                .orderByDesc(PersonInfoDO::getId);
        return selectList(lambdaWrapperX);
    }

    /**
     * 通过原生 SQL 查询签名文件 ID，绕过 MyBatis-Plus @TableLogic 自动过滤
     */
    @Select({"<script>",
        "SELECT id, sign_file_id FROM person_info",
        "WHERE id IN <foreach collection='ids' item='id' open='(' separator=',' close=')'>#{id}</foreach>",
        "AND sign_file_id IS NOT NULL",
        "</script>"})
    List<Map<String, Object>> selectSignFileMapByIds(@Param("ids") List<Long> ids);

}
