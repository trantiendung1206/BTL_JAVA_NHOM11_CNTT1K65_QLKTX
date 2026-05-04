package dao;

import model.ThamSo;
import java.sql.*;

public class ThamSoDAO {
    
    // Lấy giá trị tham số theo tên
    public double getGiaTri(String tenThamSo) {
        String sql = "SELECT GiaTri FROM THAMSO WHERE TenThamSo = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenThamSo);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("GiaTri");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    
    // Cập nhật giá trị tham số
    public boolean updateGiaTri(String tenThamSo, double giaTri) {
        String sql = "UPDATE THAMSO SET GiaTri = ? WHERE TenThamSo = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, giaTri);
            ps.setString(2, tenThamSo);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}