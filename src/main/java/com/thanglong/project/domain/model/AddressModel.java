package com.thanglong.project.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressModel {
    private Long id;
    private String username;
    private String city;
    private String province;
    private String ward;
    private String fullname;
    private String phone;
    private String note;
    private  String addressDetail;
    private boolean isDefault=false;
}
