package com.example._spoon.Repository;

import com.example._spoon.Entity.GroupBuyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GroupBuyRepository extends JpaRepository<GroupBuyEntity, Long> {
}