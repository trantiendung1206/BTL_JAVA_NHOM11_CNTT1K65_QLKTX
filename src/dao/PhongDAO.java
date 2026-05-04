package dao;

import model.Phong;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PhongDAO {
    
    // Lấy tất cả phòng
    public List<Phong> findAll() {
        List<Phong> list = new ArrayList<>();
        String sql = "SELECT * FROM PHONG ORDER BY maPhong";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapResultSetToPhong(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Lấy phòng theo mã
    public Phong findByMaPhong(String maPhong) {
        String sql = "SELECT * FROM PHONG WHERE maPhong = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToPhong(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Lấy danh sách phòng theo dãy nhà
    public List<Phong> findByTenDay(String tenDay) {
        List<Phong> list = new ArrayList<>();
        String sql = "SELECT * FROM PHONG WHERE tenDay = ? ORDER BY maPhong";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tenDay);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToPhong(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Lấy danh sách phòng còn trống (soSVHienTai < sucChua)
    public List<Phong> findPhongTrong() {
        List<Phong> list = new ArrayList<>();
        String sql = "SELECT * FROM PHONG WHERE soSVHienTai < sucChua ORDER BY maPhong";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapResultSetToPhong(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Thêm phòng
    public boolean insert(Phong p) {
        String sql = "INSERT INTO PHONG (maPhong, tenDay, sucChua, soSVHienTai, tinhTrang, giaPhongThang) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getMaPhong());
            ps.setString(2, p.getTenDay());
            ps.setInt(3, p.getSucChua());
            ps.setInt(4, p.getSoSVHienTai());
            ps.setString(5, p.getTinhTrang());
            ps.setDouble(6, p.getGiaPhongThang());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Cập nhật phòng (thường dùng để sửa tình trạng hoặc giá)
    public boolean update(Phong p) {
        String sql = "UPDATE PHONG SET tenDay=?, sucChua=?, tinhTrang=?, giaPhongThang=? WHERE maPhong=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getTenDay());
            ps.setInt(2, p.getSucChua());
            ps.setString(3, p.getTinhTrang());
            ps.setDouble(4, p.getGiaPhongThang());
            ps.setString(5, p.getMaPhong());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Xóa phòng (chỉ khi soSVHienTai = 0)
    public boolean delete(String maPhong) {
        String sql = "DELETE FROM PHONG WHERE maPhong = ? AND soSVHienTai = 0";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Cập nhật số lượng sinh viên hiện tại (trigger tự làm, nhưng có thể dùng nếu cần)
    public boolean updateSoLuongSinhVien(String maPhong, int delta) {
        String sql = "UPDATE PHONG SET soSVHienTai = soSVHienTai + ? WHERE maPhong = ? AND soSVHienTai + ? >= 0 AND soSVHienTai + ? <= sucChua";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, delta);
            ps.setString(2, maPhong);
            ps.setInt(3, delta);
            ps.setInt(4, delta);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Kiểm tra phòng còn sinh viên không
    public boolean hasSinhVien(String maPhong) {
        String sql = "SELECT soSVHienTai FROM PHONG WHERE maPhong = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maPhong);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("soSVHienTai") > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return true; // nếu không tìm thấy thì coi như có để an toàn
    }
    
    private Phong mapResultSetToPhong(ResultSet rs) throws SQLException {
        Phong p = new Phong();
        p.setMaPhong(rs.getString("maPhong"));
        p.setTenDay(rs.getString("tenDay"));
        p.setSucChua(rs.getInt("sucChua"));
        p.setSoSVHienTai(rs.getInt("soSVHienTai"));
        p.setTinhTrang(rs.getString("tinhTrang"));
        p.setGiaPhongThang(rs.getDouble("giaPhongThang"));
        return p;
    }
}