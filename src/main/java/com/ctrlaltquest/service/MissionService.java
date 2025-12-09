package com.ctrlaltquest.service;

import com.ctrlaltquest.entity.Mission;
import com.ctrlaltquest.entity.User;
import com.ctrlaltquest.repository.MissionRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MissionService {
    @Autowired
    private MissionRepository missionRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserService userService;

    public Mission createMission(Mission mission) {
        return missionRepository.save(mission);
    }

    public List<Mission> getActiveMissions(User user) {
        return missionRepository.findByUserAndCompletedFalse(user);
    }

    public void completeMission(Long missionId) {
        Mission mission = missionRepository.findById(missionId).orElseThrow();
        // Evaluar conditions (parse JSON)
        try {
            Map<String, Object> conditions = objectMapper.readValue(mission.getConditions(), Map.class);
            // Lógica de chequeo dinámica basada en monitoring
        } catch (Exception e) {
            // Handle
        }
        mission.setCompleted(true);
        missionRepository.save(mission);
        userService.updateXp(mission.getUser().getId(), mission.getXpReward());
        // Agregar coins, items, etc.
    }
}