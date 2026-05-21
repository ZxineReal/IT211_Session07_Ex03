### Input:
- **Method parameters**:
    - `amount` (double): Số tiền giao dịch
    - `toUser` (String): Người nhận (transfer)
    - `otp` (String): Mã OTP từ người dùng

### Output:
- **Success**: String message báo thành công
- **Failure**: String message báo lỗi (Sai OTP, thiếu OTP)

## Tại sao dùng Custom Annotation (@RequiresOTP) tốt hơn Pointcut theo tên hàm?
| Tiêu chí | Custom Annotation | Pointcut theo tên hàm |
|----------|------------------|---------------------|
| **Rõ ràng ý đồ** |  `@RequiresOTP` tự documenting |  `execution(* *withdraw*(..))` ngầm định |
| **Dễ bảo trì** |  Đổi tên method vẫn hoạt động |  Đổi tên method → Aspect hỏng |
| **Kiểm soát fine-grained** |  Đánh dấu chính xác method cần bảo vệ |  Phải viết regex phức tạp |
| **Tránh false positive** |  Không lỡ áp dụng cho method không mong muốn |  Dễ bắt nhầm method khác (ex: `withdrawLog()`) |
| **Mở rộng linh hoạt** |  Thêm attribute: `@RequiresOTP(expirySeconds=30)` |  Khó mở rộng |
| **Code review** |  Nhìn annotation biết ngay yêu cầu bảo mật |  Phải nhìn sang Aspect để hiểu |
