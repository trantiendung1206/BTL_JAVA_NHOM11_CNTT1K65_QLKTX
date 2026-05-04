package dao;

import model.CSVC;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CSVCDAO {
    
    // Lấy danh sách CSVC theo mã phòng
    public List<CSVC> findByMaPhong(String maPhong) {
        List<CSVC> list = new ArrayList<>();
        String sql = "SELECT * FROM CSVC WHERE maPhong = ? ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToCSVC(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Thêm vật tư
    public boolean insert(CSVC csvc) {
        String sql = "INSERT INTO CSVC (maPhong, tenVatTu, ngayThem, tinhTrang) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, csvc.getMaPhong());
            ps.setString(2, csvc.getTenVatTu());
            ps.setDate(3, csvc.getNgayThem());
            ps.setString(4, csvc.getTinhTrang());
            int affected = ps.executeUpdate();
            if (affected > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    csvc.setId(rs.getInt(1));
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Cập nhật vật tư
    public boolean update(CSVC csvc) {
        String sql = "UPDATE CSVC SET tenVatTu=?, tinhTrang=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, csvc.getTenVatTu());
            ps.setString(2, csvc.getTinhTrang());
            ps.setInt(3, csvc.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Xóa vật tư
    public boolean delete(int id) {
        String sql = "DELETE FROM CSVC WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private CSVC mapResultSetToCSVC(ResultSet rs) throws SQLException {
        CSVC c = new CSVC();
        c.setId(rs.getInt("id"));
        c.setMaPhong(rs.getString("maPhong"));
        c.setTenVatTu(rs.getString("tenVatTu"));
        c.setNgayThem(rs.getDate("ngayThem"));
        c.setTinhTrang(rs.getString("tinhTrang"));
        return c;
    }
}