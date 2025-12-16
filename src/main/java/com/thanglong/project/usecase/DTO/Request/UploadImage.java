package com.thanglong.project.usecase.DTO.Request;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UploadImage {
    private  Integer bookId;
    private MultipartFile file;
}
