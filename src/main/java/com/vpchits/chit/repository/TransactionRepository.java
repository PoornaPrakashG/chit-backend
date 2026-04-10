package com.vpchits.chit.repository;

import com.vpchits.chit.entity.MonthlyTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<MonthlyTransaction, Integer> {
    List<MonthlyTransaction> findByPaid(boolean paid);
}