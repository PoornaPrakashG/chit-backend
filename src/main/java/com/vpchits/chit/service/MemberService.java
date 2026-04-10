package com.vpchits.chit.service;

import com.vpchits.chit.entity.Member;
import com.vpchits.chit.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    public List<Member> getMembersByGroup(int groupId) {
        return memberRepository.findByGroupId(groupId);
    }
}