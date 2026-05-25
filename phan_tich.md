# Phân tích ngắn gọn: vì sao Parameterized `{}` tối ưu hơn dùng `+`

Khi dùng nối chuỗi bằng dấu `+`, Java sẽ tạo chuỗi hoàn chỉnh **ngay lập tức** trước khi gọi hàm log.
Điều này gây tốn CPU và bộ nhớ, kể cả khi mức log hiện tại không in ra (ví dụ tắt `INFO`).

Với Parameterized Logging của SLF4J:

```java
log.info("Bắt đầu cập nhật kho cho SP: {}, SL: {}", productId, qty);
```

việc ghép chuỗi được trì hoãn trong logger và chỉ xử lý khi mức log đó đang bật.
Nhờ vậy giảm tạo object rác, giảm chi phí CPU và giúp code gọn, dễ đọc hơn.

