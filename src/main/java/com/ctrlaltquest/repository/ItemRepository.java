package com.ctrlaltquest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ctrlaltquest.entity.Item;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
}