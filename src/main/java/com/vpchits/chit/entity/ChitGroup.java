package com.vpchits.chit.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "chit_group")
@Data
public class ChitGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String groupName;
    private int chitAmount;
    private LocalDate startDate;
    private int totalMembers;

    // ✅ NEW FIELD
    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private GroupStatus status = GroupStatus.ACTIVE;

    // ✅ NEW FIELD
    @Column(name = "end_date")
    private LocalDate endDate;
}