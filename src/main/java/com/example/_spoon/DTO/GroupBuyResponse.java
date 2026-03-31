package com.example._spoon.DTO;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class GroupBuyResponse {

    private Long id;
    private String title;
    private Integer unitPrice;
    private Integer currentMembers;
    private Integer maxMembers;
    private String status;
}