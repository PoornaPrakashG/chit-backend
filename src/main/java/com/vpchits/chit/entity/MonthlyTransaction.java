package com.vpchits.chit.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class MonthlyTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int memberId;
    private String monthYear;
    private int commission;
    private int payableAmount;
    private boolean paid;
    private LocalDate paidDate;
    private String remark;
}