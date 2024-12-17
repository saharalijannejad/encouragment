package com.paya.EncouragementService.service;


import com.paya.EncouragementService.entity.RankLevelEntity;
import com.paya.EncouragementService.repository.RankLevelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RankLevelService {

    @Autowired
    private RankLevelRepository repository;

    public List<RankLevelEntity> getAllRankLevels() {
        return repository.findAll();
    }
}
