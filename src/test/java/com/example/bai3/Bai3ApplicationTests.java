package com.example.bai3;

import com.example.bai3.service.InventoryService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class Bai3ApplicationTests {

    @Test
    void updateStock_shouldRunWithoutException() {
        // Unit test đơn giản: gọi hàm và đảm bảo không phát sinh exception.
        InventoryService inventoryService = new InventoryService();
        assertDoesNotThrow(() -> inventoryService.updateStock("SP001", 10));
    }

}
