package com.photo.photoservice.storage;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StorageFactory {

    private final StorageService local;
    private final StorageService s3;

    private final String storageType;

    public StorageFactory(StorageService local,
                          StorageService s3,
                          @Value("${storage.type}") String storageType) {

        this.local = local;
        this.s3 = s3;
        this.storageType = storageType;
    }

    public StorageService getStorage(){

        if(storageType.equals("s3"))
            return s3;

        return local;
    }
}