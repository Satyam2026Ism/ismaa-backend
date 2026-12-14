package com.ismmumbai.controller;

import com.ismmumbai.dto.CommitteeMemberDTO;
import com.ismmumbai.dto.CommitteeMemberRequest;
import com.ismmumbai.service.CommitteeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/committee")
@RequiredArgsConstructor
public class AdminCommitteeController {

    private final CommitteeService committeeService;

    @GetMapping
    public List<CommitteeMemberDTO> getAll() {
        return committeeService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommitteeMemberDTO create(@RequestBody CommitteeMemberRequest req) {
        return committeeService.create(req);
    }

    @PutMapping("/{id}")
    public CommitteeMemberDTO update(@PathVariable Long id,
                                     @RequestBody CommitteeMemberRequest req) {
        return committeeService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        committeeService.delete(id);
    }
}
