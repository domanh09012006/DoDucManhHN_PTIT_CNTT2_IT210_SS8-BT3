Hàm isValid(withdrawAmount, context):
// 1. Xử lý bẫy null (Best Practice)
    Nếu withdrawAmount LÀ null:
        TRẢ VỀ true // Nhường nhiệm vụ báo lỗi null cho @NotNull

// 2. Kiểm tra điều kiện tối thiểu (Đã bao gồm bẫy số âm)
    Nếu withdrawAmount < 50000:
        TRẢ VỀ false

// 3. Kiểm tra điều kiện bội số của 10.000
    Nếu (withdrawAmount CHIA LẤY DƯ cho 10000) KHÁC 0:
        TRẢ VỀ false

// Nếu vượt qua hết
    TRẢ VỀ true