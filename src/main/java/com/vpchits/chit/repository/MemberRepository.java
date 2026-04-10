package com.vpchits.chit.repository;

import com.vpchits.chit.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Integer> {
    List<Member> findByGroupId(int groupId);
}