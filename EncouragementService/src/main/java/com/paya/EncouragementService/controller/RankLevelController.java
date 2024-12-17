package com.paya.EncouragementService.controller;


import com.paya.EncouragementService.entity.RankLevelEntity;
import com.paya.EncouragementService.service.RankLevelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rank-levels")
public class RankLevelController {

    @Autowired
    private RankLevelService service;

    // GET API برای نمایش اطلاعات
    @GetMapping
    public List<RankLevelEntity> getAllRankLevels() {
        return service.getAllRankLevels();
    }
}
