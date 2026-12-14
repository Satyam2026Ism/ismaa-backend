package com.ismmumbai.service;

import com.ismmumbai.entity.Member;
import com.ismmumbai.repository.MemberRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MemberServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @Test
    void importFromStreamParsesQuotedCsvAndDeduplicatesByLmNoAndBatch() throws Exception {
        Member existing = new Member();
        existing.setId(10L);
        existing.setLmNo("L/M No-ISMAAMUM/1995/LM/05");
        existing.setBatch(1958);
        existing.setName("Old Name");

        when(memberRepository.findAll()).thenReturn(List.of(existing));
        when(memberRepository.saveAll(anyList())).thenAnswer(inv -> inv.getArgument(0));

        String csv = """
                sl_no,name,lm_no,batch,discipline,degree,residential_address,contact_nos,email_ids,spouse_name,employment_status,member_category,passed_away,photo_url
                1,V. K. Agast,L/M No-ISMAAMUM/1995/LM/05,1958,Mining Engineering,B.Tech,"Plot 61, Vashi, Navi Mumbai",9967433290,vkagast@yahoo.com,,Retired,life,false,/uploads/members/lm_5.jpg
                2,New Alumni,L/M No-ISMAAMUM/2020/LM/400,2020,Petroleum Engineering,B.Tech,"Andheri, Mumbai",9800000000,new@example.com,,,life,false,
                ,   ,,,,,,,,,,,,,
                """;

        MemberService service = new MemberService(memberRepository);
        Map<String, Object> result = service.importFromStream(
                new ByteArrayInputStream(csv.getBytes(StandardCharsets.UTF_8)));

        assertEquals(1, result.get("imported"));
        assertEquals(1, result.get("updated"));
        assertEquals(0, result.get("skipped"));

        @SuppressWarnings("unchecked")
        ArgumentCaptor<List<Member>> captor = ArgumentCaptor.forClass(List.class);
        verify(memberRepository).saveAll(captor.capture());
        List<Member> saved = captor.getValue();
        assertEquals(2, saved.size());
        assertEquals("V. K. Agast", saved.get(0).getName());
        assertEquals("Plot 61, Vashi, Navi Mumbai", saved.get(0).getResidentialAddress());
        assertEquals("/uploads/members/lm_5.jpg", saved.get(0).getPhotoUrl());
        assertEquals("New Alumni", saved.get(1).getName());
    }

    @Test
    void importFromStreamEmptyInputReturnsZeroCounts() throws Exception {
        MemberService service = new MemberService(memberRepository);
        Map<String, Object> result = service.importFromStream(
                new ByteArrayInputStream(new byte[0]));
        assertEquals(0, result.get("imported"));
        verify(memberRepository, never()).saveAll(Collections.emptyList());
    }
}
