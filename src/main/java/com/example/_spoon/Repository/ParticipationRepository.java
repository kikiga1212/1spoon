package com.example._spoon.Repository;

import com.example._spoon.Entity.ParticipationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipationRepository
        extends JpaRepository<ParticipationEntity, Long> {

    boolean existsByGroupBuyIdAndUserId(Long groupBuyId, Long userId);
}