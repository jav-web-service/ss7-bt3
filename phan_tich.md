Input/Output định nghĩa:

Input:

withdraw(double amount, String otp)

transfer(String toUser, double amount, String otp)

getBalance()

Output:

Chuỗi thông báo kết quả giao dịch: "Rút tiền thành công", "Chuyển khoản thất bại: Sai OTP", "Số dư hiện tại là..."

Tại sao dùng Custom Annotation @RequiresOTP tối ưu hơn Pointcut quét theo tên hàm?

Pointcut theo tên hàm: Dễ sai sót, phụ thuộc vào convention đặt tên (add*, withdraw*, …). Nếu dev đặt tên khác hoặc đổi tên hàm, rule bảo mật có thể bị bỏ sót.

Custom Annotation:

Rõ ràng, tường minh: Dev chỉ cần đánh dấu @RequiresOTP vào hàm nhạy cảm.

Không phụ thuộc vào tên hàm, dễ bảo trì khi đổi tên hoặc thêm hàm mới.

Giúp phân tách rõ ràng giữa logic nghiệp vụ và logic bảo mật.

Giảm thiểu Code Tangling và Code Scattering.

Tuân thủ nguyên tắc Separation of Concerns và Open/Closed Principle (mở rộng bằng annotation, không cần sửa code cũ).