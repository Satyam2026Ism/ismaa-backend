package com.ismmumbai.service;

import com.ismmumbai.dto.CommitteeMemberDTO;
import com.ismmumbai.dto.CommitteeMemberRequest;
import com.ismmumbai.entity.CommitteeMember;
import com.ismmumbai.entity.Member;
import com.ismmumbai.repository.CommitteeMemberRepository;
import com.ismmumbai.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommitteeService {

    private final CommitteeMemberRepository committeeMemberRepository;
    private final MemberRepository memberRepository;

    // ----------------------------------------------------------------
    // Read
    // ----------------------------------------------------------------

    public List<CommitteeMemberDTO> getAll() {
        return committeeMemberRepository.findAllWithMemberOrdered()
                .stream().map(CommitteeService::toDTO).toList();
    }

    // ----------------------------------------------------------------
    // Admin write
    // ----------------------------------------------------------------

    @Transactional
    public CommitteeMemberDTO create(CommitteeMemberRequest req) {
        Member member = resolveMember(req.getMemberId());
        CommitteeMember cm = new CommitteeMember();
        cm.setMember(member);
        cm.setPost(req.getPost());
        cm.setDisplayOrder(req.getDisplayOrder());
        return toDTO(committeeMemberRepository.save(cm));
    }

    @Transactional
    public CommitteeMemberDTO update(Long id, CommitteeMemberRequest req) {
        CommitteeMember cm = findOrThrow(id);
        if (req.getMemberId() != null) {
            cm.setMember(resolveMember(req.getMemberId()));
        }
        cm.setPost(req.getPost());
        cm.setDisplayOrder(req.getDisplayOrder());
        return toDTO(committeeMemberRepository.save(cm));
    }

    @Transactional
    public void delete(Long id) {
        findOrThrow(id);
        committeeMemberRepository.deleteById(id);
    }

    // ----------------------------------------------------------------
    // Helpers
    // ----------------------------------------------------------------

    private CommitteeMember findOrThrow(Long id) {
        return committeeMemberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Committee member not found: " + id));
    }

    private Member resolveMember(Long memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Member not found: " + memberId));
    }

    private static CommitteeMemberDTO toDTO(CommitteeMember cm) {
        Member m = cm.getMember();
        return CommitteeMemberDTO.builder()
                .id(cm.getId())
                .post(cm.getPost())
                .displayOrder(cm.getDisplayOrder())
                .memberId(m.getId())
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
}
