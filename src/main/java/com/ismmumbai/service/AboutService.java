package com.ismmumbai.service;

import com.ismmumbai.dto.AboutSectionDTO;
import com.ismmumbai.dto.AboutSectionRequest;
import com.ismmumbai.entity.AboutSection;
import com.ismmumbai.repository.AboutSectionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AboutService {

    private final AboutSectionRepository aboutSectionRepository;

    public List<AboutSectionDTO> getAll() {
        return aboutSectionRepository.findAll(Sort.by("id").ascending())
                .stream().map(AboutService::toDTO).toList();
    }

    @Transactional
    public AboutSectionDTO create(AboutSectionRequest req) {
        if (!StringUtils.hasText(req.getSectionKey())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Section key is required");
        }
        String key = req.getSectionKey().trim().toLowerCase();
        if (aboutSectionRepository.findBySectionKey(key).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Section key already exists: " + key);
        }
        AboutSection section = new AboutSection();
        section.setSectionKey(key);
        section.setContent(req.getContent());
        return toDTO(aboutSectionRepository.save(section));
    }

    @Transactional
    public AboutSectionDTO update(Long id, AboutSectionRequest req) {
        AboutSection section = aboutSectionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "About section not found: " + id));
        if (StringUtils.hasText(req.getSectionKey())) {
            section.setSectionKey(req.getSectionKey().trim().toLowerCase());
        }
        section.setContent(req.getContent());
        return toDTO(aboutSectionRepository.save(section));
    }

    @Transactional
    public void delete(Long id) {
        if (!aboutSectionRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "About section not found: " + id);
        }
        aboutSectionRepository.deleteById(id);
    }

    private static AboutSectionDTO toDTO(AboutSection e) {
        return AboutSectionDTO.builder()
                .id(e.getId())
                .sectionKey(e.getSectionKey())
                .content(e.getContent())
                .build();
    }
}
