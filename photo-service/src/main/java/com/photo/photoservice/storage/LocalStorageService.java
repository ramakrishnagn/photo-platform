package com.photo.photoservice.storage;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;

@Service("local")
public class LocalStorageService implements StorageService{
    private final String uploadDir = "D:\\photo-platform\\uploads";
    @Override
    public String saveFile(MultipartFile file) {

        try {

            File dir = new File(uploadDir);

            if (!dir.exists()) {
                dir.mkdirs();
            }

            String filePath = uploadDir + "/" + file.getOriginalFilename();

            File destination = new File(filePath);

            file.transferTo(destination);

            return filePath;

        } catch (IOException e) {
            throw new RuntimeException("File upload failed", e);
        }
    }
}
