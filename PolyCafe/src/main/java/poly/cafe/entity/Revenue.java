package poly.cafe.entity;

import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

public class Revenue {
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Data
    public static class ByCategory {
        private String category; // Tên loại
        private double revenue;  // Doanh thu
        private int quantity;    // Số lượng đồ uống đã bán
        private double minPrice; // Giá bán thấp nhất
        private double maxPrice; // Giá bán cao nhất
        private double avgPrice; // Giá bán trung bình
    }

    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    @Data
    public static class ByUser {
        private String user;     // Tên đăng nhập nhân viên
        private double revenue;  // Doanh thu
        private int quantity;    // Số lượng đơn hàng đã bán
        private Date firstTime;  // Thời điểm bán đơn đầu tiên
        private Date lastTime;   // Thời điểm bán đơn cuối cùng
    }
}