package com.photo.photoservice.service;

import com.photo.photoservice.entity.Photo;
import com.photo.photoservice.event.PhotoUploadedEvent;
import com.photo.photoservice.kafka.PhotoEventProducer;
import com.photo.photoservice.repository.PhotoRepository;
import com.photo.photoservice.storage.StorageFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PhotoService {

    private final PhotoRepository repository;
    private final StorageFactory storageFactory;
    private final PhotoEventProducer producer;

    public PhotoService(PhotoRepository repository,
                        StorageFactory storageFactory,
                        PhotoEventProducer producer) {

        this.repository = repository;
        this.storageFactory = storageFactory;
        this.producer = producer;
    }

    public Photo upload(MultipartFile file, String email) {

        String path = storageFactory.getStorage().saveFile(file);

        Photo photo = new Photo();
        photo.setFileName(file.getOriginalFilename());
        photo.setFilePath(path);
        photo.setUserEmail(email);

        Photo saved = repository.save(photo);

        // EVENT TRIGGER
        PhotoUploadedEvent event = new PhotoUploadedEvent();
        event.setUserEmail(saved.getUserEmail());
        event.setFileName(saved.getFileName());
        event.setFilePath(saved.getFilePath());
        event.setPhotoId(saved.getId());
        producer.publishPhotoUploadedEvent(event);

        return saved;
    }
}