package com.example._spoon.Service;

import com.example._spoon.DTO.GroupBuyCreateRequest;
import com.example._spoon.DTO.GroupBuyResponse;
import com.example._spoon.DTO.ParticipationRequest;
import com.example._spoon.Entity.GroupBuyEntity;
import com.example._spoon.Entity.ParticipationEntity;
import com.example._spoon.Repository.GroupBuyRepository;
import com.example._spoon.Repository.ParticipationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupBuyService {

    private final GroupBuyRepository groupBuyRepository;
    private final ParticipationRepository participationRepository;

    @Transactional
    public void join(Long groupBuyId, ParticipationRequest request){

        GroupBuyEntity groupBuy = groupBuyRepository.findById(groupBuyId)
                .orElseThrow();
        if(groupBuy.getStatus() == GroupBuyEntity.Status.CLOSED){
            throw  new IllegalStateException("모집 마감");
        }

        if(participationRepository.existsByGroupBuyIdAndUserId(groupBuyId, request.getUserId())) {
            throw new IllegalStateException("이미 참여함");
        }

        int totalAmount = groupBuy.getUnitPrice() * request.getQuantity();

        ParticipationEntity participation = ParticipationEntity.builder()
                .groupBuyId(groupBuyId)
                .userId(request.getUserId())
                .quantity(request.getQuantity())
                .totalAmount(totalAmount)
                .build();

        participationRepository.save(participation);

        groupBuy.increaseMember();


    }




    public GroupBuyResponse create(GroupBuyCreateRequest request) {

        int unitPrice = request.getTotalPrice() / request.getTotalQuantity();

        GroupBuyEntity entity = GroupBuyEntity.builder()
                .title(request.getTitle())
                .totalPrice(request.getTotalPrice())
                .totalQuantity(request.getTotalQuantity())
                .unitPrice(unitPrice)
                .maxMembers(request.getMaxMembers())
                .currentMembers(0)
                .status(GroupBuyEntity.Status.RECRUITING)
                .hostId(request.getHostId())
                .build();

        GroupBuyEntity saved = groupBuyRepository.save(entity);

        return toResponse(saved);
    }

    public List<GroupBuyResponse> findAll() {
        return groupBuyRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void join(Long groupBuyId) {
        GroupBuyEntity entity = groupBuyRepository.findById(groupBuyId)
                .orElseThrow();

        entity.increaseMember();
        groupBuyRepository.save(entity);
    }

    private GroupBuyResponse toResponse(GroupBuyEntity entity) {
        return GroupBuyResponse.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .unitPrice(entity.getUnitPrice())
                .currentMembers(entity.getCurrentMembers())
                .maxMembers(entity.getMaxMembers())
                .status(entity.getStatus().name())
                .build();
    }
}
