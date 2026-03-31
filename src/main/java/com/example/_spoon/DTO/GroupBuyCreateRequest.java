package com.example._spoon.DTO;

import lombok.Getter;

@Getter
public class GroupBuyCreateRequest {

    private String title;
    private Integer totalPrice;
    private Integer totalQuantity;
    private Integer maxMembers;
    private Long hostId;
}