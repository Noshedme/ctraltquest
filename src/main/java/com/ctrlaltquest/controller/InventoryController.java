package com.ctrlaltquest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ctrlaltquest.service.InventoryService;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/add/{userId}/{itemId}")
    public ResponseEntity<Void> addItem(@PathVariable Long userId, @PathVariable Long itemId) {
        inventoryService.addItemToInventory(userId, itemId, 1);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/equip/{inventoryId}")
    public ResponseEntity<Void> equip(@PathVariable Long inventoryId) {
        inventoryService.equipItem(inventoryId);
        return ResponseEntity.ok().build();
    }
}