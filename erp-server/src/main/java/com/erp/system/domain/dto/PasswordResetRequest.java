package com.erp.system.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 管理员重置他人密码时提交的新口令。
 *
 * <p>口令必须由调用方显式指定，不再支持重置为固定默认值——默认值一旦公开可知，
 * 重置动作就等于把账号连同密码一起交出去。
 */
@Data
public class PasswordResetRequest {

    @NotBlank(message = "新密码不能为空")
    @Size(min = 8, max = 20, message = "新密码长度需在8-20个字符之间")
    private String password;
}