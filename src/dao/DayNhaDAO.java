package dao;

import model.DayNha;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DayNhaDAO {
    
    // Lấy tất cả dãy nhà
    public List<DayNha> findAll() {
        List<DayNha> list = new ArrayList<>();
        String sql = "SELECT * FROM DAYNHA ORDER BY tenDay";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DayNha dn = new DayNha();
                dn.setTenDay(rs.getString("tenDay"));
                dn.setMoTa(rs.getString("moTa"));
                list.add(dn);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}