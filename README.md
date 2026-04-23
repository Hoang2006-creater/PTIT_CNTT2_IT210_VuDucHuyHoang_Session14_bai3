Bài toán (I/O):

Input: Một đơn hàng cần xử lý, trong đó hệ thống phải trừ số lượng sản phẩm từ kho.

Output mong đợi: Kho hàng được cập nhật chính xác, không bị bán lố (overselling), ngay cả khi có nhiều luồng (thread) cùng thao tác đồng thời.

Rủi ro song hành:

Nếu 2 luồng cùng đọc số dư kho là 1, cả hai đều nghĩ rằng có thể bán.

Kết quả: cả hai cùng trừ kho, dẫn đến số dư kho âm hoặc bán vượt quá số lượng thực tế.

Giải pháp đề xuất:  
Có hai hướng phổ biến trong Hibernate/JPA:

Optimistic Locking (khóa lạc quan):

Thêm trường @Version vào entity Product.

Khi update, Hibernate kiểm tra version. Nếu version đã thay đổi (có luồng khác vừa commit), sẽ ném OptimisticLockException.

Ưu điểm: ít tốn tài nguyên, phù hợp khi xung đột hiếm.

Nhược điểm: phải retry giao dịch khi có lỗi.

Pessimistic Locking (khóa bi quan):

Khi đọc sản phẩm, dùng LockModeType.PESSIMISTIC_WRITE.

Điều này sẽ khóa dòng dữ liệu trong DB, ngăn luồng khác đọc/ghi cho đến khi transaction kết thúc.

Ưu điểm: đảm bảo chắc chắn không oversell.

Nhược điểm: dễ gây nghẽn nếu nhiều luồng cùng truy cập.

Thiết kế luồng (Flowchart/gạch đầu dòng):

Bắt đầu Transaction.

Đọc sản phẩm từ DB kèm cơ chế Lock (Optimistic/Pessimistic).

Kiểm tra số lượng tồn kho.

Nếu đủ: trừ số lượng, cập nhật DB.

Nếu không đủ: báo lỗi “Hết hàng”.

Commit Transaction.

Nếu có lỗi (OptimisticLockException hoặc Deadlock): rollback và trả thông báo “Hệ thống đang bận, vui lòng thử lại sau”.