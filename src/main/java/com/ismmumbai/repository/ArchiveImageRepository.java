package com.ismmumbai.repository;

import com.ismmumbai.entity.ArchiveImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArchiveImageRepository extends JpaRepository<ArchiveImage, Long> {

    List<ArchiveImage> findAllByOrderByYearDesc();

    List<ArchiveImage> findByYearOrderByUploadedAtDesc(Integer year);
}
