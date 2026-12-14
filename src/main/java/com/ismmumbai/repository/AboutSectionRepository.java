package com.ismmumbai.repository;

import com.ismmumbai.entity.AboutSection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AboutSectionRepository extends JpaRepository<AboutSection, Long> {

    Optional<AboutSection> findBySectionKey(String sectionKey);
}
