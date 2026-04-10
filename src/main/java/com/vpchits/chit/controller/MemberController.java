package com.vpchits.chit.controller;

import com.vpchits.chit.entity.Member;
import com.vpchits.chit.repository.MemberRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberRepository repo;
    public MemberController(MemberRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Member save(@RequestBody Member m) {
        return repo.save(m);
    }

    @GetMapping("/group/{groupId}")
    public List<Member> byGroup(@PathVariable int groupId) {
        return repo.findByGroupId(groupId);
    }
}
