package com.vpchits.chit.service;


import com.vpchits.chit.entity.SmsLog;
import com.vpchits.chit.repository.SmsLogRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SmsService {

    private final SmsLogRepository repo;

    public SmsService(SmsLogRepository repo) {
        this.repo = repo;
    }

    public void sendSms(String mobile, String message) {
        System.out.println("SMS SENT: " + mobile);

        SmsLog log = new SmsLog();
        log.setMobile(mobile);
        log.setMessage(message);
        log.setSentDate(LocalDateTime.now());
        log.setStatus("SUCCESS");

        repo.save(log);
    }
}

