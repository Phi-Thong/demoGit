package poly.cafe;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import poly.cafe.entity.Category;
import poly.cafe.util.XJdbc;

/**
 *
 * @author ADMIN
 */
public class Test {

    public static void main(String[] args) {
        // 1. Thêm mới (INSERT)
        System.out.println("Thêm mới dữ liệu:");
        String insertSql = "INSERT INTO Categories (Id, Name) VALUES (?, ?)";
        int bien1 = XJdbc.executeUpdate(insertSql, "C01", "Loại 1");
        int bien2 = XJdbc.executeUpdate(insertSql, "C02", "Loại 2");
        System.out.println("Đã thêm " + (bien1 + bien2) + " bản ghi.");

        // 2. Truy vấn nhiều bản ghi (ResultSet)
        System.out.println("\nTruy vấn nhiều bản ghi:");
        String selectSql = "SELECT * FROM Categories WHERE Name LIKE ?";
        try (ResultSet rs = XJdbc.executeQuery(selectSql, "%Loại%")) {
            while (rs.next()) {
                System.out.println(rs.getString("Id") + " - " + rs.getString("Name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // 3. Truy xuất nhiều bản ghi và chuyển sang List<Bean>
        System.out.println("\nTruy xuất nhiều bản ghi và chuyển sang List<Category>:");
        List<Category> categories = XJdbc.getBeanList(Category.class, selectSql, "%Loại%");
        for (Category c : categories) {
            System.out.println(c);
        }

        // 4. Truy xuất một bản ghi và chuyển sang Bean
        System.out.println("\nTruy xuất một bản ghi duy nhất và chuyển sang Category:");
        String oneSql = "SELECT * FROM Categories WHERE Id = ?";
        Category cat = XJdbc.getSingleBean(Category.class, oneSql, "C05");
        if (cat != null) {
            System.out.println(cat);
        } else {
            System.out.println("Không tìm thấy bản ghi với Id = C05");
        }

        // 5. Truy vấn 1 giá trị
        System.out.println("\nTruy vấn 1 giá trị (max Id):");
        String maxSql = "SELECT MAX(Id) FROM Categories WHERE Name LIKE ?";
        String maxId = XJdbc.getValue(maxSql, "%Loại%");
        System.out.println("Max Id: " + maxId);
    }
}
