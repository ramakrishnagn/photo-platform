package com.photo.photoservice.repository;

import com.photo.photoservice.entity.Photo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotoRepository extends JpaRepository<Photo,Long> {

}
