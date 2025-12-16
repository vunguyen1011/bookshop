package com.thanglong.project.usecase.DTO.Response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiResponse<T> {
    @Builder.Default
    private int code=200;
     private T data;
        private String message;
}
