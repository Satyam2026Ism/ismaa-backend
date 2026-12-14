package com.ismmumbai.controller;

import com.ismmumbai.entity.Member;
import com.ismmumbai.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/stats")
@RequiredArgsConstructor
public class AdminStatsController {

    private final MemberRepository memberRepository;
    private final CommitteeMemberRepository committeeMemberRepository;
    private final EventRepository eventRepository;
    private final GalleryImageRepository galleryImageRepository;
    private final ArchiveImageRepository archiveImageRepository;
    private final ChapterRepository chapterRepository;
    private final CarouselImageRepository carouselImageRepository;
    private final GuestHouseBookingRepository guestHouseBookingRepository;

    @GetMapping
    public Map<String, Long> getStats() {
        List<Member> members = memberRepository.findAll();
        long total = members.size();
        long active = members.stream().filter(m -> !Boolean.TRUE.equals(m.getPassedAway())).count();
        long passedAway = total - active;
        long life = members.stream().filter(m -> "life".equalsIgnoreCase(m.getMemberCategory())).count();
        long annual = members.stream().filter(m -> "annual".equalsIgnoreCase(m.getMemberCategory())).count();
        long non = members.stream().filter(m -> "non".equalsIgnoreCase(m.getMemberCategory())).count();
        long withPhotos = members.stream()
                .filter(m -> m.getPhotoUrl() != null && !m.getPhotoUrl().isBlank())
                .count();

        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("totalMembers", total);
        stats.put("activeMembers", active);
        stats.put("passedAwayMembers", passedAway);
        stats.put("lifeMembers", life);
        stats.put("annualMembers", annual);
        stats.put("nonMembers", non);
        stats.put("membersWithPhotos", withPhotos);
        stats.put("committeeCount", committeeMemberRepository.count());
        stats.put("eventsCount", eventRepository.count());
        stats.put("galleryCount", galleryImageRepository.count());
        stats.put("archivesCount", archiveImageRepository.count());
        stats.put("chaptersCount", chapterRepository.count());
        stats.put("carouselCount", carouselImageRepository.count());
        stats.put("bookingsCount", guestHouseBookingRepository.count());
        stats.put("pendingBookingsCount", guestHouseBookingRepository.countByStatus("PENDING"));
        return stats;
    }
}
