package cn.iocoder.yudao.module.qualitysafety.dal.mysql.projectInformationFill;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.qualitysafety.controller.admin.projectInformationFill.vo.ProjectInformationFillPageReqVO;
import cn.iocoder.yudao.module.qualitysafety.dal.dataobject.projectInformationFill.ProjectInformationFillDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 项目信息填报 Mapper
 *
 * @author xu
 */
@Mapper
public interface ProjectInformationFillMapper extends BaseMapperX<ProjectInformationFillDO> {

    default PageResult<ProjectInformationFillDO> selectPage(ProjectInformationFillPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProjectInformationFillDO>()
                .eqIfPresent(ProjectInformationFillDO::getProjectManageId, reqVO.getProjectManageId())
                .eqIfPresent(ProjectInformationFillDO::getQuarter, reqVO.getQuarter())
                .eqIfPresent(ProjectInformationFillDO::getTableTitle, reqVO.getTableTitle())
                .eqIfPresent(ProjectInformationFillDO::getIsNewProject, reqVO.getIsNewProject())
                .eqIfPresent(ProjectInformationFillDO::getIsCompanyReviewPassed, reqVO.getIsCompanyReviewPassed())
                .eqIfPresent(ProjectInformationFillDO::getIsOfflineReview, reqVO.getIsOfflineReview())
                .eqIfPresent(ProjectInformationFillDO::getReviewFormSelection, reqVO.getReviewFormSelection())
                .likeIfPresent(ProjectInformationFillDO::getProjectName, reqVO.getProjectName())
                .eqIfPresent(ProjectInformationFillDO::getProjectNumber, reqVO.getProjectNumber())
                .eqIfPresent(ProjectInformationFillDO::getProjectType, reqVO.getProjectType())
                .eqIfPresent(ProjectInformationFillDO::getProjectLevel, reqVO.getProjectLevel())
                .eqIfPresent(ProjectInformationFillDO::getProjectCategory, reqVO.getProjectCategory())
                .eqIfPresent(ProjectInformationFillDO::getEngineeringCategory, reqVO.getEngineeringCategory())
                .eqIfPresent(ProjectInformationFillDO::getLevel, reqVO.getLevel())
                .eqIfPresent(ProjectInformationFillDO::getProjectCompetentDept, reqVO.getProjectCompetentDept())
                .eqIfPresent(ProjectInformationFillDO::getAcceptMode, reqVO.getAcceptMode())
                .eqIfPresent(ProjectInformationFillDO::getProjectUnit, reqVO.getProjectUnit())
                .eqIfPresent(ProjectInformationFillDO::getWorkstation, reqVO.getWorkstation())
                .eqIfPresent(ProjectInformationFillDO::getProjectLocation, reqVO.getProjectLocation())
                .likeIfPresent(ProjectInformationFillDO::getContractName, reqVO.getContractName())
                .eqIfPresent(ProjectInformationFillDO::getContractNumber, reqVO.getContractNumber())
                .betweenIfPresent(ProjectInformationFillDO::getContractSigningTime, reqVO.getContractSigningTime())
                .eqIfPresent(ProjectInformationFillDO::getClientUnit, reqVO.getClientUnit())
                .betweenIfPresent(ProjectInformationFillDO::getProjectStartTime, reqVO.getProjectStartTime())
                .betweenIfPresent(ProjectInformationFillDO::getProjectPlannedCompletionTime, reqVO.getProjectPlannedCompletionTime())
                .eqIfPresent(ProjectInformationFillDO::getTotalProjectInvestment, reqVO.getTotalProjectInvestment())
                .eqIfPresent(ProjectInformationFillDO::getMigrantInvestment, reqVO.getMigrantInvestment())
                .eqIfPresent(ProjectInformationFillDO::getContractAmount, reqVO.getContractAmount())
                .eqIfPresent(ProjectInformationFillDO::getEngineeringScale, reqVO.getEngineeringScale())
                .eqIfPresent(ProjectInformationFillDO::getProjectManager, reqVO.getProjectManager())
                .eqIfPresent(ProjectInformationFillDO::getOtherParticipants, reqVO.getOtherParticipants())
                .eqIfPresent(ProjectInformationFillDO::getOtherRelatedDescription, reqVO.getOtherRelatedDescription())
                .eqIfPresent(ProjectInformationFillDO::getMainWorkContent, reqVO.getMainWorkContent())
                .eqIfPresent(ProjectInformationFillDO::getConstructionDays, reqVO.getConstructionDays())
                .eqIfPresent(ProjectInformationFillDO::getIsIncludedInNationalPlatform, reqVO.getIsIncludedInNationalPlatform())
                .eqIfPresent(ProjectInformationFillDO::getIsPlatformInfoConsistent, reqVO.getIsPlatformInfoConsistent())
                .eqIfPresent(ProjectInformationFillDO::getInconsistentDescription, reqVO.getInconsistentDescription())
                .eqIfPresent(ProjectInformationFillDO::getHazardousEngineering, reqVO.getHazardousEngineering())
                .eqIfPresent(ProjectInformationFillDO::getSpecialEquipment, reqVO.getSpecialEquipment())
                .eqIfPresent(ProjectInformationFillDO::getProfessionalEngineer, reqVO.getProfessionalEngineer())
                .eqIfPresent(ProjectInformationFillDO::getOtherRelatedNotes, reqVO.getOtherRelatedNotes())
                .eqIfPresent(ProjectInformationFillDO::getIsRecord, reqVO.getIsRecord())
                .eqIfPresent(ProjectInformationFillDO::getFilingDepartment, reqVO.getFilingDepartment())
                .eqIfPresent(ProjectInformationFillDO::getFilingDirector, reqVO.getFilingDirector())
                .eqIfPresent(ProjectInformationFillDO::getFilingProfessionalSupervisor, reqVO.getFilingProfessionalSupervisor())
                .eqIfPresent(ProjectInformationFillDO::getFilingSupervisor, reqVO.getFilingSupervisor())
                .eqIfPresent(ProjectInformationFillDO::getProjectDirector, reqVO.getProjectDirector())
                .eqIfPresent(ProjectInformationFillDO::getProfessionalSupervisor, reqVO.getProfessionalSupervisor())
                .eqIfPresent(ProjectInformationFillDO::getSupervisor, reqVO.getSupervisor())
                .eqIfPresent(ProjectInformationFillDO::getProjectProgressId, reqVO.getProjectProgressId())
                .eqIfPresent(ProjectInformationFillDO::getProjectTechSystemFileId, reqVO.getProjectTechSystemFileId())
                .eqIfPresent(ProjectInformationFillDO::getAchievementReportId, reqVO.getAchievementReportId())
                .eqIfPresent(ProjectInformationFillDO::getProjectAcceptanceId, reqVO.getProjectAcceptanceId())
                .eqIfPresent(ProjectInformationFillDO::getProjectScheduleId, reqVO.getProjectScheduleId())
                .eqIfPresent(ProjectInformationFillDO::getHazardousEngineeringManagementId, reqVO.getHazardousEngineeringManagementId())
                .eqIfPresent(ProjectInformationFillDO::getSpecialEquipmentManagementId, reqVO.getSpecialEquipmentManagementId())
                .betweenIfPresent(ProjectInformationFillDO::getCreateTime, reqVO.getCreateTime())
                .eqIfPresent(ProjectInformationFillDO::getUserId, reqVO.getUserId())
                .eqIfPresent(ProjectInformationFillDO::getDeptId, reqVO.getDeptId())
                .eqIfPresent(ProjectInformationFillDO::getProcessInstanceId, reqVO.getProcessInstanceId())
                .eqIfPresent(ProjectInformationFillDO::getProcessStatus, reqVO.getProcessStatus())
                .eqIfPresent(ProjectInformationFillDO::getBpmType, reqVO.getBpmType())
                .orderByDesc(ProjectInformationFillDO::getId));
    }

}
