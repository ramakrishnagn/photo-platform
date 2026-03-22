package com.photo.photoservice.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PhotoEventProducer {

    private final KafkaTemplate<String, PhotoUploadedEvent> kafkaTemplate;

    public PhotoEventProducer(KafkaTemplate<String,PhotoUploadedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishPhotoUploadedEvent(PhotoUploadedEvent event) {

        kafkaTemplate.send("photo-uploaded", event);

        System.out.println("Photo event sent to Kafka: " + event);
    }
}