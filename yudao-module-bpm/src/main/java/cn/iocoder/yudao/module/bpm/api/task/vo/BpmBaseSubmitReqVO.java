package cn.iocoder.yudao.module.bpm.api.task.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Map;

/**
 * @author shiyi
 */
@Data
public class BpmBaseSubmitReqVO {


    @Schema(description = "流程动态变量 (如：自选审批人 dynamicAssigneeMap 等)", example = "{\"dynamicAssigneeMap\": {\"Activity_1\": 101}}")
    private Map<String, Object> variables;

}

