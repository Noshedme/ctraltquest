package com.ctrlaltquest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ctrlaltquest.entity.Boss;

@Repository
public interface BossRepository extends JpaRepository<Boss, Long> {
}