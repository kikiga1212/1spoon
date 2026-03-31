package com.example._spoon.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/** ====== 소분모임 ========== */
@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupBuyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;                    // 모임 id

    private String title;               // 상품명
    private Integer totalPrice;         // 총 구매금액
    private Integer totalQuantity;      // 총 수량
    private Integer unitPrice;          // 1인당 가격(자동계산)

    private Integer maxMembers;         // 최대 참여 인원
    private Integer currentMembers;     // 현재 참여 인원

    private LocalDateTime createdAt;
    private LocalDateTime closedAt;

    @Version
    private Long version;

    @Enumerated(EnumType.STRING)
    private Status status;

    private Long hostId; // 연관관계 대신 ID만 사용 , 모임장

    public enum Status {
        RECRUITING, CLOSED
    }

    public void increaseMember() {
        this.currentMembers++;
        if (this.currentMembers >= this.maxMembers) {
            this.status = Status.CLOSED;
        }
    }
}
