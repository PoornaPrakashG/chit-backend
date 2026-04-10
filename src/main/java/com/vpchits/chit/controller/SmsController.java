package com.vpchits.chit.controller;

import com.vpchits.chit.entity.SmsLog;
import com.vpchits.chit.repository.SmsLogRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sms")
public class SmsController {

    private final SmsLogRepository repo;
    public SmsController(SmsLogRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/logs")
    public List<SmsLog> logs() {
        return repo.findAll();
    }
}