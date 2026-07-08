package cn.iocoder.yudao.module.person.controller.admin.info.vo;

import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.module.infra.controller.admin.file.vo.file.FileRespVO;
import com.alibaba.fastjson.JSONArray;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "管理后台 - 人员-个人业绩 Response VO")
@Data
@ExcelIgnoreUnannotated
public class PersonInfoPerformanceRespVO {

    @Schema(description = "唯一标识符", requiredMode = Schema.RequiredMode.REQUIRED, example = "14011")
    @ExcelProperty("唯一标识符")
    private Long id;

    @Schema(description = "人员ID，关联person_info.id", requiredMode = Schema.RequiredMode.REQUIRED, example = "11509")
    @ExcelProperty("人员ID，关联person_info.id")
    private Long personId;

    @Schema(description = "项目名称", example = "赵六")
    @ExcelProperty("项目名称")
    private String projectName;

    @Schema(description = "项目类型", example = "1")
    @ExcelProperty("项目类型")
    private String projectType;

    @Schema(description = "项目等级")
    @ExcelProperty("项目等级")
    private String projectLevel;

    @Schema(description = "担任岗位")
    @ExcelProperty("担任岗位")
    private String jobPosition;

    @Schema(description = "服务期限")
    @ExcelProperty("服务期限")
    private String servicePeriod;

    @Schema(description = "上传相关资料文件ID，关联infra_file.id")
    @ExcelProperty("相关资料文件")
    private List<FileRespVO> performanceFileList;
    private JSONArray performanceFileIds;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
