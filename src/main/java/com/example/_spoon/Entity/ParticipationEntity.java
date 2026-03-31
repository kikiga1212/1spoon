package com.example._spoon.Entity;

import jakarta.persistence.*;
import jakarta.transaction.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParticipationEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;            // 참여 id

    private Long groupBuyId;    // 모임
    private Long userId;        // 참여자

    private Integer quantity;   // 신청수량
    private Integer totalAmount;// 낼 금액

    @Enumerated(EnumType.STRING)
    private Status status; // REQUESTED, CONFIRMED, CANCELED

    public enum Status {
        REQUESTED,
        CONFIRMED,
        CANCELED
    }
}