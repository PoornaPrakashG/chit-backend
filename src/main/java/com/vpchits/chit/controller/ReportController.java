package com.vpchits.chit.controller;

import com.vpchits.chit.entity.MonthlyTransaction;
import com.vpchits.chit.repository.TransactionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final TransactionRepository repo;
    public ReportController(TransactionRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/paid")
    public List<MonthlyTransaction> paid() {
        return repo.findByPaid(true);
    }

    @GetMapping("/pending")
    public List<MonthlyTransaction> pending() {
        return repo.findByPaid(false);
    }
}
