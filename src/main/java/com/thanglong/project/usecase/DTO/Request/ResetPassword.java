package com.thanglong.project.usecase.DTO.Request;

import lombok.Getter;

@Getter
public class ResetPassword {
    private String email;
    private String otp;
    private String newPassword;

}
