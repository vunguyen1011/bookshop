package com.thanglong.project.usecase.DTO.Request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AddressDTO {

    private String city;
    private String province;
    private String ward;
    private String fullname;
    private String phone;
    private String note;
    private  String addressDetail;
}
