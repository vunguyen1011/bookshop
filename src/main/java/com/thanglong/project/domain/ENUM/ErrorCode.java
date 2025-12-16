package com.thanglong.project.domain.ENUM;

public enum ErrorCode {

    // 🔐 AUTH & USER (1000–1099)
    INVALID_CREDENTIALS(1000, "Thông tin đăng nhập không hợp lệ"),
    USER_NOT_FOUND(1001, "Không tìm thấy người dùng"),
    USER_NOT_ACTIVE(1002, "Người dùng không hoạt động"),
    USER_IS_DELETED(1003, "Người dùng bị xóa"),
    USER_ALREADY_EXISTS(1004, "Người dùng đã tồn tại"),
    PASSWORD_NOT_MATCH(1005, "Mật khẩu không khớp"),
    TOKEN_EXPIRED(1006, "Token đã hết hạn"),
    INVALID_REQUEST_DATA(1007, "Dữ liệu yêu cầu không hợp lệ"),
    TOKEN_INVALID(1008, "Token không hợp lệ"),
    TOKEN_REVOKED_OR_INVALID(1009, "Token đã bị thu hồi hoặc không hợp lệ"),

    // 🌍 ADDRESS (1100–1199)
    ADDRESS_NOT_FOUND(1100, "Địa chỉ không tồn tại hoặc không hợp lệ"),

    // 🏷️ ROLE & PROVIDER (1200–1299)
    ROLE_NOT_FOUND(1200, "Vai trò không tồn tại"),
    PROVIDER_NOT_FOUND(1201, "Provider không tồn tại"),
    PROVIDER_NOT_SUPPORTED(1202, "Provider không được hỗ trợ"),
    OTP_NOT_CORRECT(1203, "Mã OTP không chính xác"),

    // 🧩 ATTRIBUTE (1300–1399)
    ATTRIBUTE_NOT_FOUND(1300, "Thuộc tính không tồn tại"),
    ATTRIBUTE_ALREADY_EXIST(1301, "Thuộc tính đã tồn tại"),
    ATTRIBUTE_DETAIL_NOT_FOUND(1302, "Chi tiết thuộc tính không tồn tại"),
    ATTRIBUTE_DETAIL_ALREADY_EXIST(1303, "Chi tiết thuộc tính đã tồn tại"),
    ATTRIBUTE_DETAIL_ID_REQUIRED(1304, "Thiếu ID chi tiết thuộc tính"),
    ATTRIBUTE_DETAIL_VALUE_REQUIRED(1305, "Thiếu giá trị chi tiết thuộc tính"),

    // 🏢 BRAND & CATEGORY (1400–1499)
    BRAND_NOT_FOUND(1400, "Không tìm thấy nhãn hàng"),
    BRAND_ALREADY_EXIST(1401, "Nhãn hàng đã tồn tại"),

    CATEGORY_NOT_FOUND(1402, "Không tìm thấy danh mục"),
    CATEGORY_ALREADY_EXIST(1403, "Danh mục đã tồn tại"),
    CATEGORY_PARENT_NOT_FOUND(1404,"Không tìm thấy danh mục cha"),
    CATEGORY_INVALID_PARENT(1405,"Danh mục cha không phù hợp "),
    CATEGORY_HAS_CHILD(1406,"Tồn tại danh mục con"),

    // 📦 PRODUCT & VARIANT (1500–1599)
    PRODUCT_NOT_FOUND(1500, "Sản phẩm không tồn tại"),
    PRODUCT_ALREADY_EXIST(1501, "Sản phẩm đã tồn tại"),
    PRODUCT_VARIANT_NOT_FOUND(1502, "Không tìm thấy biến thể sản phẩm"),

    // 📚 BOOK (1600–1699)
    BOOK_NOT_FOUND(1600, "Sách không tồn tại"),
    BOOK_TITLE_ALREADY_EXISTS(1601, "Sách đã tồn tại"),
    TITLE_REQUIRED(1602, "Thiếu tiêu đề sách"),

    // 🛒 CART (1700–1799)
    CART_ITEM_NOT_FOUND(1700, "Mục giỏ hàng không tồn tại"),
    CART_IS_EMPTY(1701,"Giỏ hàng trống"),
    NOT_ENOUGH_STOCK(1701, "Không đủ hàng trong kho"),
    ITEM_NOT_FOUND(1702, "Vật phẩm không tồn tại"),

    // 📁 FILE & IMAGE (1800–1899)
    FILE_READ_ERROR(1800, "Lỗi đọc file"),
    IMAGE_PROCESSING_ERROR(1801, "Ảnh không thể xử lý"),

    //
    ORDER_NOT_FOUND(1901,"Đơn hàng không tìm thấy"),
    INVALID_REQUEST(1902,"Trạng thái không hợp lệ" ),
    INVALID_SIGNATURE(1903,"Không thể xác nhận thanh toán"),
    ORDER_ACCESS_DENIED(1904,"Không thể xác minh đơn hàng của bạn"),
    ORDER_IS_NOT_DELIVERED(1905,"Đơn hàng chưa hoàn thành"),

    //
    REVIEW_ALREADY_EXISTS(2001,"Nội dung đánh giá đã được thực hiện");

    private final int code;
    private final String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
