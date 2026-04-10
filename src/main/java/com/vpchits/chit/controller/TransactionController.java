package com.vpchits.chit.controller;

import com.vpchits.chit.entity.MonthlyTransaction;
import com.vpchits.chit.repository.TransactionRepository;
import com.vpchits.chit.service.SmsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    private final TransactionRepository transactionRepository;
    private final SmsService smsService;

    public TransactionController(
            TransactionRepository transactionRepository,
            SmsService smsService) {
        this.transactionRepository = transactionRepository;
        this.smsService = smsService;
    }

    @PostMapping
    public MonthlyTransaction saveTransaction(
            @RequestBody MonthlyTransaction transaction) {

        MonthlyTransaction saved =
                transactionRepository.save(transaction);

        if (saved.isPaid()) {
            smsService.sendSms(
                    "8870434635",
                    "Payment received ₹" + saved.getPayableAmount()
            );
        }

        return saved;
    }
}