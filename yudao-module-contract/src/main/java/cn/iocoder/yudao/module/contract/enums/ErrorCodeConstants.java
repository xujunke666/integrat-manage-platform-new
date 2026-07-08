package cn.iocoder.yudao.module.contract.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {

    // ========== 合同管理-项目/采购评审
    ErrorCode PROJECT_PURCHASE_NOT_EXISTS = new ErrorCode(2_004_001_001, "合同管理-项目/采购评审不存在");
    // ========== 项目要求确定与评审表（咨询）
    ErrorCode REVIEW_CONSULTATION_NOT_EXISTS = new ErrorCode(2_004_001_002, "项目要求确定与评审表（咨询）不存在");
    // ========== 项目要求确定与评审表（工程监理）
    ErrorCode REVIEW_ENGINEERING_SUPERVISION_NOT_EXISTS = new ErrorCode(2_004_001_003, "项目要求确定与评审表（工程监理）不存在");
    // ========== 项目要求确定与评审表（项目管理）
    ErrorCode REVIEW_MANAGEMENT_NOT_EXISTS = new ErrorCode(2_004_001_004, "项目要求确定与评审表（项目管理）不存在");
    // ========== 项目要求确定与评审表（科研）
    ErrorCode REVIEW_RESEARCH_NOT_EXISTS = new ErrorCode(2_004_001_005, "项目要求确定与评审表（科研）不存在");
    // ========== 项目要求确定与评审表（监督评估）
    ErrorCode REVIEW_SUPERVISION_NOT_EXISTS = new ErrorCode(2_004_001_006, "项目要求确定与评审表（监督评估）不存在");
    // ========== 采购评审
    ErrorCode VEHICLE_PURCHASE_REVIEW_NOT_EXISTS = new ErrorCode(2_004_001_007, "采购评审不存在");
    // ========== 招标/采购项目信息
    ErrorCode VEHICLE_TENDER_INFO_NOT_EXISTS = new ErrorCode(2_004_001_008, "招标/采购项目信息不存在");
    // ========== 合同审签单
    ErrorCode REVIEW_SIGN_NOT_EXISTS = new ErrorCode(2_004_001_009, "合同审签单不存在");
    // ========== 合同汇总
    ErrorCode SUMMARY_NOT_EXISTS = new ErrorCode(2_004_001_010, "合同汇总不存在");
}

