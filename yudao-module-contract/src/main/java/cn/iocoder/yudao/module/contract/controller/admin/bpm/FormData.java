package cn.iocoder.yudao.module.contract.controller.admin.bpm;

import com.alibaba.fastjson.annotation.JSONType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@JSONType
@NoArgsConstructor
@AllArgsConstructor
public class FormData {

    // 字段名
    private String approvalResult;
    // 字段名
    private String filedName;
    // 签名图片URL
    private String signPicUrl;
    // 审批意见/原因
    private String reason;
    // 审批日期
    private String approvalDate;
    // 动态表单字段列表
    private List<FormJson> formJsons;

}
