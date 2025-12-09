package com.ctrlaltquest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ctrlaltquest.entity.UserBossEncounter;

@Repository
public interface UserBossEncounterRepository extends JpaRepository<UserBossEncounter, Long> {
}