package com.example._spoon.Controller;

import com.example._spoon.DTO.GroupBuyCreateRequest;
import com.example._spoon.DTO.GroupBuyResponse;
import com.example._spoon.DTO.ParticipationRequest;
import com.example._spoon.Service.GroupBuyService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/group-buys")
public class GroupBuyController {

    private final GroupBuyService groupBuyService;

    @PostMapping
    public GroupBuyResponse create(@RequestBody GroupBuyCreateRequest request) {
        return groupBuyService.create(request);
    }

    @GetMapping
    public List<GroupBuyResponse> findAll() {
        return groupBuyService.findAll();
    }

    @PostMapping("/{id}/join")
    public void join(@PathVariable Long id,
                     @RequestBody ParticipationRequest request) {
        groupBuyService.join(id, request);
    }
}