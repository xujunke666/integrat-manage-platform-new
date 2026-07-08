package cn.iocoder.yudao.module.achievement.controller.admin.review.vo;

import com.alibaba.fastjson.annotation.JSONType;
import lombok.Data;

import java.util.List;


@Data
@JSONType
public class FormData {

    //字段名
    private String approvalResult;
    //字段名
    private String filedName;
    // 签名图片URL
    private String signPicUrl;
    // 审批意见/原因
    private String reason;
    // 审批日期
    private String approvalDate;
    // 动态表单字段列表
    private List<FormJson> formJsons;

    // 必须有无参构造函数
    public FormData() {}

}
