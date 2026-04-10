package com.vpchits.chit.repository;

import com.vpchits.chit.entity.SmsLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SmsLogRepository extends JpaRepository<SmsLog, Integer> {
}