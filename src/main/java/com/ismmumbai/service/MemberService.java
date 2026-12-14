package com.ismmumbai.service;

import com.ismmumbai.dto.MemberDTO;
import com.ismmumbai.dto.MemberRequest;
import com.ismmumbai.entity.Member;
import com.ismmumbai.repository.MemberRepository;
import com.ismmumbai.specification.MemberSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    // ----------------------------------------------------------------
    // Public read
    // ----------------------------------------------------------------

    public List<MemberDTO> search(String searchName, Integer batch, String discipline,
                                   String degree, String category, String employmentStatus,
                                   Boolean passedAway) {
        Specification<Member> spec = MemberSpecification.withFilters(
                searchName, batch, discipline, degree, category, employmentStatus, passedAway);
        return memberRepository.findAll(spec, Sort.by("slNo").ascending())
                .stream().map(MemberService::toDTO).toList();
    }

    // ----------------------------------------------------------------
    // Admin read
    // ----------------------------------------------------------------

    public List<MemberDTO> getAllForAdmin() {
        return memberRepository.findAll(Sort.by("slNo").ascending())
                .stream().map(MemberService::toDTO).toList();
    }

    // ----------------------------------------------------------------
    // Admin write
    // ----------------------------------------------------------------

    @Transactional
    public MemberDTO create(MemberRequest req) {
        validateMemberRequest(req);
        Member m = new Member();
        apply(m, req);
        m.setCreatedAt(LocalDateTime.now());
        return toDTO(memberRepository.save(m));
    }

    @Transactional
    public MemberDTO update(Long id, MemberRequest req) {
        validateMemberRequest(req);
        Member m = findOrThrow(id);
        apply(m, req);
        return toDTO(memberRepository.save(m));
    }

    @Transactional
    public void delete(Long id) {
        findOrThrow(id);
        memberRepository.deleteById(id);
    }

    @Transactional
    public Map<String, Object> importCsv(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CSV file must not be empty");
        }
        try (InputStream in = file.getInputStream()) {
            return importFromStream(in);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unable to read CSV: " + e.getMessage());
        }
    }

    @Transactional
    public Map<String, Object> importFromStream(InputStream in) throws IOException {
        List<List<String>> rows = parseCsv(in);
        if (rows.isEmpty()) {
            return Map.of("imported", 0, "updated", 0, "skipped", 0);
        }

        List<String> headers = rows.get(0).stream()
                .map(h -> h.replace("\uFEFF", "").trim().toLowerCase())
                .toList();

        Map<String, Integer> colIndex = new HashMap<>();
        for (int i = 0; i < headers.size(); i++) {
            colIndex.put(headers.get(i), i);
        }

        if (!colIndex.containsKey("name")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "CSV must include a 'name' column");
        }

        Map<String, Member> existingByLm = new HashMap<>();
        for (Member existing : memberRepository.findAll()) {
            if (StringUtils.hasText(existing.getLmNo())) {
                existingByLm.put(normalizeKey(existing.getLmNo(), existing.getBatch()), existing);
            }
        }

        int imported = 0;
        int updated = 0;
        int skipped = 0;
        List<Member> toSave = new ArrayList<>();

        for (int r = 1; r < rows.size(); r++) {
            List<String> row = rows.get(r);
            String name = cell(row, colIndex, "name");
            if (!StringUtils.hasText(name)) {
                skipped++;
                continue;
            }

            Integer slNo = parseInt(cell(row, colIndex, "sl_no"));
            String lmNo = cell(row, colIndex, "lm_no");
            Integer batch = parseInt(cell(row, colIndex, "batch"));
            String key = StringUtils.hasText(lmNo) ? normalizeKey(lmNo, batch) : "";

            Member m = (!key.isEmpty() && existingByLm.containsKey(key))
                    ? existingByLm.get(key)
                    : null;
            boolean isNew = (m == null);
            if (isNew) {
                m = new Member();
                m.setCreatedAt(LocalDateTime.now());
            }

            m.setSlNo(slNo);
            m.setName(name);
            m.setLmNo(lmNo);
            m.setBatch(batch);
            m.setDiscipline(cell(row, colIndex, "discipline", "descipline"));
            m.setDegree(cell(row, colIndex, "degree"));
            m.setResidentialAddress(cell(row, colIndex, "residential_address"));
            m.setContactNos(cell(row, colIndex, "contact_nos"));
            m.setEmailIds(cell(row, colIndex, "email_ids"));
            m.setSpouseName(cell(row, colIndex, "spouse_name"));
            m.setEmploymentStatus(cell(row, colIndex, "employment_status"));
            String cat = cell(row, colIndex, "member_category");
            m.setMemberCategory(StringUtils.hasText(cat) ? cat.toLowerCase() : "life");
            m.setPassedAway(parseBool(cell(row, colIndex, "passed_away")));
            String photoUrl = cell(row, colIndex, "photo_url");
            if (StringUtils.hasText(photoUrl) || isNew) {
                m.setPhotoUrl(StringUtils.hasText(photoUrl) ? photoUrl : null);
            }

            toSave.add(m);
            if (!key.isEmpty()) existingByLm.put(key, m);
            if (isNew) imported++;
            else updated++;
        }

        memberRepository.saveAll(toSave);
        return Map.of("imported", imported, "updated", updated, "skipped", skipped);
    }

    // ----------------------------------------------------------------
    // Helpers
    // ----------------------------------------------------------------

    private Member findOrThrow(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Member not found: " + id));
    }

    private static void validateMemberRequest(MemberRequest req) {
        if (req == null || !StringUtils.hasText(req.getName()) || req.getName().trim().length() < 2) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Member name must be at least 2 characters.");
        }
        if (req.getBatch() != null && (req.getBatch() < 1926 || req.getBatch() > 2100)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Batch year must be between 1926 and 2100.");
        }
        if (StringUtils.hasText(req.getEmailIds())) {
            for (String raw : req.getEmailIds().split(",")) {
                String em = raw.trim();
                if (!em.isEmpty() && !em.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid email address: " + em);
                }
            }
        }
    }

    private static void apply(Member m, MemberRequest req) {
        m.setSlNo(req.getSlNo());
        m.setName(req.getName());
        m.setLmNo(req.getLmNo());
        m.setBatch(req.getBatch());
        m.setDiscipline(req.getDiscipline());
        m.setDegree(req.getDegree());
        m.setResidentialAddress(req.getResidentialAddress());
        m.setContactNos(req.getContactNos());
        m.setEmailIds(req.getEmailIds());
        m.setSpouseName(req.getSpouseName());
        m.setEmploymentStatus(req.getEmploymentStatus());
        m.setMemberCategory(req.getMemberCategory());
        m.setPassedAway(req.getPassedAway() != null ? req.getPassedAway() : false);
        m.setPhotoUrl(req.getPhotoUrl());
    }

    static MemberDTO toDTO(Member m) {
        return MemberDTO.builder()
                .id(m.getId())
                .slNo(m.getSlNo())
                .name(m.getName())
                .lmNo(m.getLmNo())
                .batch(m.getBatch())
                .discipline(m.getDiscipline())
                .degree(m.getDegree())
                .residentialAddress(m.getResidentialAddress())
                .contactNos(m.getContactNos())
                .emailIds(m.getEmailIds())
                .spouseName(m.getSpouseName())
                .employmentStatus(m.getEmploymentStatus())
                .memberCategory(m.getMemberCategory())
                .passedAway(m.getPassedAway())
                .photoUrl(m.getPhotoUrl())
                .createdAt(m.getCreatedAt())
                .build();
    }

    private static String normalizeKey(String lmNo, Integer batch) {
        return lmNo.trim().toLowerCase().replaceAll("\\s+", "") + "|" + (batch == null ? "" : batch);
    }

    private static String cell(List<String> row, Map<String, Integer> colIndex, String... names) {
        for (String name : names) {
            Integer idx = colIndex.get(name);
            if (idx != null && idx < row.size()) {
                String val = row.get(idx);
                if (StringUtils.hasText(val)) return val.trim();
            }
        }
        return null;
    }

    private static Integer parseInt(String s) {
        if (!StringUtils.hasText(s)) return null;
        try {
            return Integer.parseInt(s.trim().replaceAll("[^0-9-]", ""));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static boolean parseBool(String s) {
        if (!StringUtils.hasText(s)) return false;
        String v = s.trim().toLowerCase();
        return v.equals("true") || v.equals("1") || v.equals("yes");
    }

    private static List<List<String>> parseCsv(InputStream in) throws IOException {
        String content;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append('\n');
            }
            content = sb.toString();
        }
        List<List<String>> rows = new ArrayList<>();
        List<String> currentRow = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < content.length(); i++) {
            char c = content.charAt(i);
            if (inQuotes) {
                if (c == '"') {
                    if (i + 1 < content.length() && content.charAt(i + 1) == '"') {
                        field.append('"');
                        i++;
                    } else {
                        inQuotes = false;
                    }
                } else {
                    field.append(c);
                }
            } else {
                if (c == '"') {
                    inQuotes = true;
                } else if (c == ',') {
                    currentRow.add(field.toString());
                    field.setLength(0);
                } else if (c == '\n') {
                    currentRow.add(field.toString());
                    field.setLength(0);
                    if (currentRow.stream().anyMatch(StringUtils::hasText)) {
                        rows.add(currentRow);
                    }
                    currentRow = new ArrayList<>();
                } else if (c != '\r') {
                    field.append(c);
                }
            }
        }
        if (field.length() > 0 || !currentRow.isEmpty()) {
            currentRow.add(field.toString());
            if (currentRow.stream().anyMatch(StringUtils::hasText)) {
                rows.add(currentRow);
            }
        }
        return rows;
    }
}
