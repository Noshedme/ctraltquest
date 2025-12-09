package com.ctrlaltquest.service;

import com.ctrlaltquest.entity.Boss;
import com.ctrlaltquest.entity.UserBossEncounter;
import com.ctrlaltquest.repository.BossRepository;
import com.ctrlaltquest.repository.UserBossEncounterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BossService {
    @Autowired
    private BossRepository bossRepository;

    @Autowired
    private UserBossEncounterRepository userBossEncounterRepository;

    @Autowired
    private UserService userService;

    public UserBossEncounter spawnBoss(Long userId, Long bossId) {
        Boss boss = bossRepository.findById(bossId).orElseThrow();
        UserBossEncounter encounter = new UserBossEncounter();
        // Set user, boss, hpRemaining = boss.getHp()
        return userBossEncounterRepository.save(encounter);
    }

    public void defeatBoss(Long encounterId) {
        UserBossEncounter encounter = userBossEncounterRepository.findById(encounterId).orElseThrow();
        encounter.setDefeated(true);
        userBossEncounterRepository.save(encounter);
        userService.updateXp(encounter.getUser().getId(), encounter.getBoss().getXpReward());
    }
}