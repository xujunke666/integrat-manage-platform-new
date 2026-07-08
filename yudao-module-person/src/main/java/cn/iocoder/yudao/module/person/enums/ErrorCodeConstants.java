package cn.iocoder.yudao.module.person.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {
    ErrorCode INFO_NOT_EXISTS = new ErrorCode(1_004_001_001, "人员信息不存在");
    ErrorCode INFO_EDUCATION_NOT_EXISTS = new ErrorCode(1_004_001_002, "人员学历不存在");
    ErrorCode INFO_AWARD_NOT_EXISTS = new ErrorCode(1_004_001_003, "人员奖项不存在");
    ErrorCode INFO_CERTIFICATE_NOT_EXISTS = new ErrorCode(1_004_001_004, "人员职业证书不存在");
    ErrorCode INFO_CONTRACT_NOT_EXISTS = new ErrorCode(1_004_001_005, "人员合同信息不存在");
    ErrorCode INFO_PROFESSIONAL_TITLE_NOT_EXISTS = new ErrorCode(1_004_001_006, "人员职称不存在");


    // ========== 聘用报批
    ErrorCode APPROVAL_NOT_EXISTS = new ErrorCode(2_004_001_001, "聘用报批不存在");
    // ========== 招聘管理
    ErrorCode HIRE_NOT_EXISTS = new ErrorCode(2_004_001_002, "招聘管理不存在");
    // ========== 招聘条件
    ErrorCode HIRE_CONDITION_NOT_EXISTS = new ErrorCode(2_004_001_003, "招聘条件不存在");
    // ========== 调岗管理
    ErrorCode JOB_TRANSFER_NOT_EXISTS = new ErrorCode(2_004_001_004, "调岗管理不存在");
    // ========== 新增人员工资定级
    ErrorCode SALARY_LEVEL_NOT_EXISTS = new ErrorCode(2_004_001_005, "新增人员工资定级不存在");
    // ========== 离职审批
    ErrorCode RESIGN_NOT_EXISTS = new ErrorCode(2_004_001_006, "离职审批不存在");
    // ========== 人员培训计划审批
    ErrorCode TRAIN_PLAN_NOT_EXISTS = new ErrorCode(2_004_001_007, "人员培训计划审批不存在");
    // ========== 人员增减
    ErrorCode CHANGE_NOT_EXISTS = new ErrorCode(2_004_001_008, "人员增减不存在");
    // ========== 在职职工工资变更
    ErrorCode SALARY_CHANGE_NOT_EXISTS = new ErrorCode(2_004_001_009, "在职职工工资变更不存在");
    // ========== 劳动合同续订变更
    ErrorCode CONTRACT_CHANGE_NOT_EXISTS = new ErrorCode(2_004_001_010, "劳动合同续订变更不存在");
    // ========== 试用期考核
    ErrorCode CHECK_NOT_EXISTS = new ErrorCode(2_004_001_011, "试用期考核不存在");

    // ========== 退休员工审核
    ErrorCode RETIREMENT_NOT_EXISTS = new ErrorCode(2_004_001_012, "退休员工审核不存在");
    // ========== 请假报告
    ErrorCode LEAVE_REPORT_NOT_EXISTS = new ErrorCode(2_004_001_013, "请假报告不存在");
    // ========== 请假报告关联
    ErrorCode LEAVE_REPORT_DATA_NOT_EXISTS = new ErrorCode(2_004_001_014, "请假报告关联不存在");
    // ========== 人员增减 当月记录已存在
    ErrorCode CHANGE_HAS_EXISTS = new ErrorCode(2_004_001_015, "当月人员增减已存在");
    // ========== 新增人员工资定级
    ErrorCode SALARY_LEVEL_HAS_EXISTS = new ErrorCode(2_004_001_016, "当月人员工资定级已存在");
    // ========== 培训信息汇总 TODO 补充编号 ==========
    ErrorCode TRAINING_INFO_NOT_EXISTS = new ErrorCode(2_004_001_017, "培训信息汇总不存在");
}

