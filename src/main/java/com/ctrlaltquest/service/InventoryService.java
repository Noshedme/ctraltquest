package com.ctrlaltquest.service;

import com.ctrlaltquest.entity.Item;
import com.ctrlaltquest.entity.UserInventory;
import com.ctrlaltquest.repository.ItemRepository;
import com.ctrlaltquest.repository.UserInventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {
    @Autowired
    private UserInventoryRepository userInventoryRepository;

    @Autowired
    private ItemRepository itemRepository;

    public void addItemToInventory(Long userId, Long itemId, int quantity) {
        Item item = itemRepository.findById(itemId).orElseThrow();
        UserInventory inventory = new UserInventory();
        // Set user, item, quantity
        userInventoryRepository.save(inventory);
    }

    public void equipItem(Long inventoryId) {
        UserInventory inventory = userInventoryRepository.findById(inventoryId).orElseThrow();
        inventory.setEquipped(true);
        userInventoryRepository.save(inventory);
        // Aplicar effects dinámicos
    }
}