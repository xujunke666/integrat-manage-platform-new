package cn.iocoder.yudao.module.supplier.controller.admin.info.vo.shareholder;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Schema(description = "管理后台 - 股东信息保存 Request VO")
@Data
public class ShareholderInfoSaveReqVO {

    @Schema(description = "股东名称")
    private String shareholderName;

    @Schema(description = "股东类型")
    private String shareholderType;

    @Schema(description = "持股比例(%)")
    private String shareholdingRatio;

    @Schema(description = "认缴出资额(万元)")
    private String subscribedCapital;

    @Schema(description = "认缴出资日期")
    private Date subscriptionDate;

    @Schema(description = "任职职务")
    private String position;

    @Schema(description = "备注")
    private String remarks;
}