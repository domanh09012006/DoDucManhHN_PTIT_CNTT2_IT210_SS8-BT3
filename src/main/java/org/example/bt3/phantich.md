Input/Output: Nhận vào: Số tiền rút (ví dụ: withdrawAmount = 60000).
Trả về: Đúng (true) hoặc Sai (false).

giải pháp: * Nếu người dùng không nhập gì (null), Validator này sẽ cho qua (trả về true) để nhường lại
việc báo lỗi "chưa nhập tiền" cho thằng @NotNull lo. Tránh việc màn hình hiện 2 lỗi đỏ chót cùng một lúc.