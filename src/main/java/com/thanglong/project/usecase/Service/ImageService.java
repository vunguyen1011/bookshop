package com.thanglong.project.usecase.Service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.thanglong.project.domain.ENUM.ErrorCode;
import com.thanglong.project.domain.model.BookModel;
import com.thanglong.project.domain.model.ImageModel;
import com.thanglong.project.domain.repository.BookRepository;
import com.thanglong.project.domain.repository.ImageRepository; // SỬA 1: Dùng ImageRepository
import com.thanglong.project.usecase.DTO.Request.UploadImage;
import com.thanglong.project.usecase.Exception.WebErrorConfig;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@Service
public class ImageService {
    private final Cloudinary cloudinary;
    private final BookRepository bookRepository;
    private final ImageRepository imageRepository; // SỬA 2: Inject ImageRepository (interface)

        @Async
        public void uploadMultipleImagesForBook(List<byte[]> fileList, Integer bookId) {
            // 1️⃣ Tìm biến thể sản phẩm
            var book = bookRepository.findById(bookId)
                    .orElseThrow(() -> new WebErrorConfig(ErrorCode.PRODUCT_VARIANT_NOT_FOUND));

            // 2️⃣ Danh sách ảnh đã upload thành công
            List<ImageModel> uploadedImages = new ArrayList<>();

            fileList.forEach(fileData -> {
                try {
                    Map<?, ?> uploadResult = cloudinary.uploader()
                            .upload(fileData, ObjectUtils.emptyMap());
                    String imageUrl = uploadResult.get("secure_url").toString();
                    ImageModel image = ImageModel.builder()
                            .url(imageUrl)
                            .bookId(bookId)
                            .build();
                    ImageModel saved = imageRepository.save(image);
                    uploadedImages.add(saved);
                    log.info("✅ Uploaded image for variant {}: {}", bookId, imageUrl);

                } catch (IOException e) {
                    log.error("❌ Upload failed for variant {}: {}", bookId, e.getMessage());
                }
            });


        }
    public List<ImageModel> getImagesByBookId(Integer bookId) {
        return imageRepository.findAllByBookId(bookId);
    }
   public  void delete(Integer id){
        imageRepository.delete(id);
   }
    public ImageModel uploadImage(UploadImage image) throws IOException {
        BookModel bookModel = bookRepository.findById(image.getBookId())
                .orElseThrow(() -> new WebErrorConfig(ErrorCode.BOOK_NOT_FOUND));

        Map<?, ?> uploadResult = cloudinary.uploader()
                .upload(image.getFile().getBytes(), ObjectUtils.emptyMap());

        String imageUrl = uploadResult.get("secure_url").toString();
        ImageModel imageModel = ImageModel.builder()
                .url(imageUrl)
                .bookId(image.getBookId())
                .build();

        return imageRepository.save(imageModel);

    }
    public List<ImageModel> getAllImages(){
        return imageRepository.findAll();
    }
    public void delteImageByBookId(Integer bookId){
        imageRepository.deleteByBookId(bookId);
    }



}
