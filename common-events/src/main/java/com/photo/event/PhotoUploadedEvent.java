package com.photo.event;

import lombok.Data;

@Data
public class PhotoUploadedEvent {

    private Long photoId;
    private String fileName;
    private String userEmail;
    private String filePath;
}