package com.photo.photoservice.storage;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service("s3")
public class S3StorageService implements StorageService {

    @Override
    public String saveFile(MultipartFile file){

        // later we integrate AWS SDK

        System.out.println("Uploading file to S3");

        return "s3-url-placeholder";
    }
}