package com.example.dream_shop.services.Image;

import com.example.dream_shop.Dto.ImageDto;
import com.example.dream_shop.model.Image;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IImageService {
    Image getImageById(Long id);
    void deleteImageById(Long id);
    List<ImageDto> saveImages(List<MultipartFile> file, long productId);
    void updateImage(MultipartFile file, long imageId);
}
