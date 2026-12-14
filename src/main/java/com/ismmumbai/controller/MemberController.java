package com.ismmumbai.controller;

import com.ismmumbai.dto.MemberDTO;
import com.ismmumbai.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping
    public List<MemberDTO> search(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Integer batch,
            @RequestParam(required = false) String discipline,
            @RequestParam(required = false) String degree,
            @RequestParam(required = false) String category,
            @RequestParam(name = "employment_status", required = false) String employmentStatus,
            @RequestParam(name = "passed_away", required = false, defaultValue = "false") Boolean passedAway
    ) {
        return memberService.search(search, batch, discipline, degree, category, employmentStatus, passedAway);
    }
}
