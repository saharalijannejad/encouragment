package com.paya.EncouragementService.entity;

import com.paya.EncouragementService.repository.RankLevelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private RankLevelRepository repository;

    @Override
    public void run(String... args) throws Exception {
        // داده‌های تستی
        repository.save(new RankLevelEntity(15, 1, "سطح شغلی 1", 5));
        repository.save(new RankLevelEntity(16, 1, "سطح شغلی 2", 5));
        repository.save(new RankLevelEntity(17, 2, "سطح شغلی 3", 6));
        repository.save(new RankLevelEntity(18, 2, "سطح شغلی 4", 6));
        repository.save(new RankLevelEntity(19, 3, "سطح شغلی 5", 7));
        repository.save(new RankLevelEntity(20, 3, "سطح شغلی 6", 7));
        repository.save(new RankLevelEntity(21, 4, "سطح شغلی 7", 8));
        repository.save(new RankLevelEntity(22, 4, "سطح شغلی 8", 8));
    }
}
