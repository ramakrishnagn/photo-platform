package com.photo.photoservice.controller;

import com.photo.photoservice.entity.Photo;
import com.photo.photoservice.service.PhotoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/photos")
public class PhotoController {
    private final PhotoService service;

    public PhotoController(PhotoService service) {
        this.service = service;
    }
    @PostMapping("/upload")
    public Photo uploadPhoto(MultipartFile file, String email){
        return service.upload(file, email);
    }


}
