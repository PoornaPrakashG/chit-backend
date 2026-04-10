package com.vpchits.chit.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "member")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "member_name")
    private String memberName;

    @Column(name = "mobile_number")
    private String mobileNumber;

    @Column(name = "group_id")
    private int groupId;

    // ✅ Explicit getters & setters (NO Lombok, no confusion)

}