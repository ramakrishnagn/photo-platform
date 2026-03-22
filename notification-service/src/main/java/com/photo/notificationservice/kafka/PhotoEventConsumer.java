package com.photo.notificationservice.kafka;


import com.photo.event.PhotoUploadedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PhotoEventConsumer {

    @KafkaListener(topics = "photo-uploaded", groupId = "notification-group")
    public void consume(PhotoUploadedEvent event) {

        System.out.println("Notification Service received event:");
        System.out.println("Photo ID: " + event.getPhotoId());
        System.out.println("User Email: " + event.getUserEmail());
        System.out.println("File Name: " + event.getFileName());

        // future step
        // send email / push notification
    }
}