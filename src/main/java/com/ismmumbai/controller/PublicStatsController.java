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
@RequestMapping("/api/stats")
@RequiredArgsConstructor
public class PublicStatsController {

    private final MemberRepository memberRepository;
    private final CommitteeMemberRepository committeeMemberRepository;
    private final ChapterRepository chapterRepository;
    private final EventRepository eventRepository;

    @GetMapping
    public Map<String, Long> getPublicStats() {
        List<Member> members = memberRepository.findAll();
        long total = members.size();
        long active = members.stream().filter(m -> !Boolean.TRUE.equals(m.getPassedAway())).count();

        Map<String, Long> out = new LinkedHashMap<>();
        out.put("totalMembers", total);
        out.put("activeMembers", active);
        out.put("passedAwayMembers", total - active);
        out.put("committeeCount", committeeMemberRepository.count());
        out.put("chaptersCount", chapterRepository.count());
        out.put("eventsCount", eventRepository.count());
        return out;
    }
}
