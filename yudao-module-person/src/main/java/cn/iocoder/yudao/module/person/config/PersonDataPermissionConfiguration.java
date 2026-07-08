package cn.iocoder.yudao.module.person.config;

import cn.iocoder.yudao.framework.datapermission.core.rule.dept.DeptDataPermissionRuleCustomizer;
import cn.iocoder.yudao.module.person.dal.dataobject.approval.ApprovalDO;
import cn.iocoder.yudao.module.person.dal.dataobject.change.ChangeDO;
import cn.iocoder.yudao.module.person.dal.dataobject.check.CheckDO;
import cn.iocoder.yudao.module.person.dal.dataobject.hire.HireDO;
import cn.iocoder.yudao.module.person.dal.dataobject.info.PersonInfoDO;
import cn.iocoder.yudao.module.person.dal.dataobject.jobTransfer.JobTransferDO;
import cn.iocoder.yudao.module.person.dal.dataobject.leaveReport.LeaveReportDO;
import cn.iocoder.yudao.module.person.dal.dataobject.resign.ResignDO;
import cn.iocoder.yudao.module.person.dal.dataobject.retirement.RetirementDO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryChange.SalaryChangeDO;
import cn.iocoder.yudao.module.person.dal.dataobject.salaryLevel.SalaryLevelDO;
import cn.iocoder.yudao.module.person.dal.dataobject.trainPlan.TrainPlanDO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 人员 模块的数据权限 Configuration
 *
 * @author 芋道源码
 */
@Configuration(proxyBeanMethods = false)
public class PersonDataPermissionConfiguration {

    @Bean
    public DeptDataPermissionRuleCustomizer personDataPermissionRuleCustomizer() {
        return rule -> {
            // dept
            rule.addDeptColumn(PersonInfoDO.class);
            rule.addDeptColumn(ApprovalDO.class);
            rule.addDeptColumn(ChangeDO.class);
            rule.addDeptColumn(CheckDO.class);
            rule.addDeptColumn(HireDO.class);
            rule.addDeptColumn(JobTransferDO.class);
            rule.addDeptColumn(ResignDO.class);
            rule.addDeptColumn(SalaryChangeDO.class);
            rule.addDeptColumn(SalaryLevelDO.class);
            rule.addDeptColumn(TrainPlanDO.class);
            rule.addDeptColumn(RetirementDO.class);
            rule.addDeptColumn(LeaveReportDO.class);
            // user
            rule.addUserColumn(PersonInfoDO.class,"id");
            rule.addUserColumn(ApprovalDO.class);
            rule.addUserColumn(ChangeDO.class);
            rule.addUserColumn(CheckDO.class);
            rule.addUserColumn(HireDO.class);
            rule.addUserColumn(JobTransferDO.class);
            rule.addUserColumn(ResignDO.class);
            rule.addUserColumn(SalaryChangeDO.class);
            rule.addUserColumn(SalaryLevelDO.class);
            rule.addUserColumn(TrainPlanDO.class);
            rule.addUserColumn(RetirementDO.class);
            rule.addUserColumn(LeaveReportDO.class);
        };
    }

}
