package com.example._spoon.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/** ====== 사용자 ========== */
@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;            // 사용자 id

    private String nickname;    // 닉네임
    private String phone;       // 연락처

    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role {
        HOST, MEMBER            // 호스트 / 멤버
    }
}