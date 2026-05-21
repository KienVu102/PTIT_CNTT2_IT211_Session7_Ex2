# Phân tích Bài 2 - Chặn hành động bằng ngoại lệ

Trong Spring AOP, `@Before` advice chạy **trước** phương thức gốc.  
Nếu trong advice chỉ `System.out.println(...)` thì luồng chạy **không bị lỗi** và không bị dừng lại, nên Spring sẽ tiếp tục gọi phương thức gốc (`addProduct`).

Nói cách khác:
- `println` chỉ là side-effect để ghi log.
- `println` không tạo exception.
- Không có exception => không có tín hiệu thất bại => phương thức gốc vẫn thực thi bình thường.

Để chặn hành động, advice phải ném ngoại lệ runtime (ví dụ `RuntimeException` hoặc `AccessDeniedException`).  
Khi exception được ném ra trong `@Before`, Spring sẽ dừng chuỗi gọi ngay lập tức và phương thức gốc sẽ **không được chạy**.
