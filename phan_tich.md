# Bài 5: Trạm gác lỗi AOP & Log Structured (JSON/MDC)

### 2 Lý do JSON Log vượt trội hoàn toàn Text Log trên các hệ thống Monitor (ELK/Datadog):

#### 1. Khả năng Chỉ mục hóa (Indexing) và Truy vấn chính xác tuyệt đối
* **Với Text Log:** Các hệ thống như Elasticsearch phải dùng các bộ lọc phức tạp (Regex/Grok pattern) để bóc tách text thô. Nếu Dev thay đổi cú pháp in log, toàn bộ bộ lọc sẽ bị lỗi.
* **Với JSON Log:** Mọi trường dữ liệu đã được định khuôn sẵn dưới dạng `Key-Value` (ví dụ: `{"requestId": "abc-123", "code": "EXPIRED"}`). Các hệ thống monitor sẽ tự động nhận diện và tạo chỉ mục (Index) cho từng Key. Khi cần tìm kiếm, Ops/Dev chỉ cần gõ đúng từ khóa `requestId: "abc-123"` hoặc `level: "ERROR"`, hệ thống sẽ trả kết quả ngay lập tức trong mili-giây thay vì phải quét toàn bộ văn bản thô.

#### 2. Dễ dàng tổng hợp dữ liệu (Aggregation) và Vẽ biểu đồ thời gian thực
* Vì JSON tách biệt rõ ràng các trường dữ liệu như `errorCode`, `executionTime`, `userId`, hệ thống Monitor có thể dễ dàng thực hiện các phép toán thống kê (Group by, Sum, Average).
* Từ đó, sếp và đội ngũ vận hành có thể vẽ được các biểu đồ trực quan theo thời gian thực (Real-time Dashboard) như: *Biểu đồ tỉ lệ lỗi 5xx trong 5 phút qua*, *Thống kê mã giảm giá nào đang bị nhập sai nhiều nhất*, điều mà Text log thô không thể làm được một cách hiệu quả.