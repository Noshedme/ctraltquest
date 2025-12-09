package com.ctrlaltquest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ctrlaltquest.entity.UserInventory;

@Repository
public interface UserInventoryRepository extends JpaRepository<UserInventory, Long> {
}