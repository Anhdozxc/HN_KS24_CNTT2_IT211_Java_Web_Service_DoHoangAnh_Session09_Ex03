package com.example.bai3.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryService {

    public void updateStock(String productId, int qty) {
        // Dùng placeholder {} để chỉ format chuỗi khi mức log INFO được bật.
        log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);

        // TODO: Bổ sung nghiệp vụ cập nhật tồn kho thực tế ở đây.
    }
}

