package com.ctrlaltquest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ctrlaltquest.entity.Achievement;

@Repository
public interface AchievementRepository extends JpaRepository<Achievement, Long> {
}