package com.ismmumbai.repository;

import com.ismmumbai.entity.CommitteeMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CommitteeMemberRepository extends JpaRepository<CommitteeMember, Long> {

    @Query("SELECT cm FROM CommitteeMember cm JOIN FETCH cm.member ORDER BY cm.displayOrder ASC")
    List<CommitteeMember> findAllWithMemberOrdered();
}
