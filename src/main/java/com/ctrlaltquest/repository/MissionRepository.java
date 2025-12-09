package com.ctrlaltquest.repository;

import com.ctrlaltquest.entity.Mission;
import com.ctrlaltquest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MissionRepository extends JpaRepository<Mission, Long> {
    List<Mission> findByUserAndCompletedFalse(User user);
}