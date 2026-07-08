package cn.iocoder.yudao.module.contract.dal.dataobject.reviewSign;

import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.contract.controller.admin.bpm.FormData;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

/**
 * 合同审签单 DO
 *
 * @author xu
 */
@TableName(value = "contract_review_sign", autoResultMap = true)
@KeySequence("contract_review_sign_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewSignDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    /**
     * 合同名称
     */
    private String projectName;
    /**
     * 合同编号
     */
    private String projectNumber;
    /**
     * 合同签约方资质 1：个人 ， 2：单位
     */
    private String contractSignQualification;
    /**
     * 合同签约方名称
     */
    private String contractSignName;
    /**
     * 合同分级 1：一般合同 2：重要合同
     */
    private String contractLevel;
    /**
     * 项目类别
     */
    private String projectCategory;
    /**
     * 合同金额(元)
     */
    private String contractAmount;
    /**
     * 业务分类
     */
    private String businessClassify;
    /**
     * 项目等级
     */
    private String projectLevel;
    /**
     * 合同签订日期
     */
    private LocalDateTime contractSignTime;
    /**
     * 合同执行起始日期
     */
    private LocalDateTime contractExecStartTime;
    /**
     * 合同执行完成日期
     */
    private LocalDateTime contractExecEndTime;
    /**
     * 合同承接方式
     */
    private String contractUndertakeMethod;
    /**
     * 是否外协/采购/对外支付合同 1：是 ，2：否
     */
    private String isOtherContract;
    /**
     * 承办单位 1：集团 ，2：公司
     */
    private String organizer;
    /**
     * 承办部门
     */
    private String organizeDept;
    /**
     * 承办人
     */
    private String organizePerson;
    /**
     * 是否需要法人签字 1：是 ，2：否
     */
    private String isCorporationSign;
    /**
     * 法律顾问意见
     */
    private String opinionLegalCounsel;
    /**
     * 法律顾问意见附件
     */
    private String opinionLegalCounselAttachmentIds;
    /**
     * 评审表
     */
    private String onlineAttachmentLink;
    /**
     * 评审表id
     */
    private String onlineContractId;
    /**
     * 评审表-线下附件链接
     */
    private String offlineAttachmentLinkIds;
    /**
     * 合同审签稿
     */
    private String contractReviewApprovalDraftIds;
    /**
     * 待审签合同相关附件
     */
    private String contractPendingReviewAttachmentIds;
    /**
     * 盖章合同原件
     */
    private String stampedOriginalContractIds;
    /**
     * 合同主要内容及要求、办理依据
     */
    private String mainContent;
    /**
     * 费用付款方式
     */
    private String payMethod;
    /**
     * 情况说明
     */
    private String situationDescription;
    /**
     * 承办人
     */
    private String undertaker;
    /**
     * 流程状态：未发起,审批中,审批通过
     */
    private String processStatus;
    /**
     * 主合同信息JSON对象
     */
    private String mainContractInformation;
    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 流程实例的编号
     */
    private String processInstanceId;
    /**
     * 评审表类型
     */
    private String reviewType;
    /**
     * 合同类型
     */
    private String contractType;
    /**
     * 资金来源
     */
    private String capitalSource;
    /**
     * 是否参加会议
     */
    private String isAttendMeeting;
    /**
     *  会议类型
     */
    private String meetingType;
    /**
     * 乙方是否为法定代表人（是/否）
     */
    @TableField("is_party_b_legal_representative")
    private String isPartyBLegalRepresentative;
    /**
     * 授权委托书列表
     */
    private String authorizationLetterIds;
    /**
     * 进度计划
     */
    private String progressPlan;

}
