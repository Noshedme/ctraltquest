package com.ctrlaltquest.service;

import com.ctrlaltquest.entity.Achievement;
import com.ctrlaltquest.entity.User;
import com.ctrlaltquest.entity.UserAchievement;
import com.ctrlaltquest.repository.AchievementRepository;
import com.ctrlaltquest.repository.UserAchievementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AchievementService {
    @Autowired
    private AchievementRepository achievementRepository;

    @Autowired
    private UserAchievementRepository userAchievementRepository;

    @Autowired
    private UserService userService;

    public void unlockAchievement(User user, Long achievementId) {
        Achievement achievement = achievementRepository.findById(achievementId).orElseThrow();
        UserAchievement ua = new UserAchievement();
        ua.setUser(user);
        ua.setAchievement(achievement);
        userAchievementRepository.save(ua);
        userService.updateXp(user.getId(), achievement.getXpReward());
        // Notificaciones, etc.
    }
}