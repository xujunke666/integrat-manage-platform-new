package cn.iocoder.yudao.module.system.controller.admin.user.vo.profile;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

@Schema(description = "管理后台 - 用户个人中心更新密码 Request VO")
@Data
public class UserProfileUpdatePasswordReqVO {

    @Schema(description = "旧密码", requiredMode = Schema.RequiredMode.REQUIRED, example = "123456")
    @NotEmpty(message = "旧密码不能为空")
    @Length(min = 12, max = 20, message = "密码长度为 12-20 位")
    private String oldPassword;

    @Schema(description = "新密码", requiredMode = Schema.RequiredMode.REQUIRED, example = "654321")
    @NotEmpty(message = "新密码不能为空")
    @Length(min = 12, max = 20, message = "密码长度为 12-20 位")
    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[\\d\\p{Punct}]).{12,30}$",
            message = "用户密码必须包含大写字母、小写字母及特殊字符或数字组成")
    private String newPassword;

}
