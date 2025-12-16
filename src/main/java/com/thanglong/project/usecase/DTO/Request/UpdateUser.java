package com.thanglong.project.usecase.DTO.Request;

import lombok.Data;

@Data
public class UpdateUser {
    private String firstName;
    private String lastName;
    private Boolean gender;
}
