package com.ismmumbai.controller;

import com.ismmumbai.dto.CommitteeMemberDTO;
import com.ismmumbai.service.CommitteeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/committee")
@RequiredArgsConstructor
public class CommitteeController {

    private final CommitteeService committeeService;

    @GetMapping
    public List<CommitteeMemberDTO> getAll() {
        return committeeService.getAll();
    }
}
