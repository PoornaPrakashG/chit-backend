package com.vpchits.chit.service;

import com.vpchits.chit.entity.Member;
import com.vpchits.chit.entity.MonthlyTransaction;
import com.vpchits.chit.repository.MemberRepository;
import com.vpchits.chit.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private SmsService smsService;

    public MonthlyTransaction saveTransaction(MonthlyTransaction tx) {

        MonthlyTransaction saved = transactionRepository.save(tx);

        if (tx.isPaid()) {
            Member member = memberRepository.findById(tx.getMemberId()).get();

            smsService.sendSms(
                    member.getMobileNumber(),
                    "Payment received ₹" + tx.getPayableAmount()
            );
        }

        return saved;
    }
}