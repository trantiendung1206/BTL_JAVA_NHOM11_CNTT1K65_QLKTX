package dao;

import model.SinhVien;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SinhVienDAO {
    
    // Lấy tất cả sinh viên chưa bị xóa mềm (daRoi = 0)
    public List<SinhVien> findAll() {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SINHVIEN WHERE daRoi = 0 ORDER BY maSV";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapResultSetToSinhVien(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Tìm sinh viên theo mã SV (kể cả đã xóa)
    public SinhVien findByMaSV(String maSV) {
        String sql = "SELECT * FROM SINHVIEN WHERE maSV = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToSinhVien(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Tìm kiếm sinh viên theo mã SV (chỉ những chưa xóa)
public SinhVien timTheoMaSV(String maSV) {
    String sql = "SELECT * FROM SINHVIEN WHERE maSV = ? AND daRoi = 0";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, maSV);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return mapResultSetToSinhVien(rs);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}
    
    // Thêm sinh viên mới (chưa ở phòng)
    public boolean insert(SinhVien sv) {
        String sql = "INSERT INTO SINHVIEN (maSV, hoTen, gioiTinh, email, ngaySinh, queQuan, maPhong, ngayDangKy, ngayHetHan, daRoi) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getMaSV());
            ps.setString(2, sv.getHoTen());
            ps.setString(3, sv.getGioiTinh());
            ps.setString(4, sv.getEmail());
            ps.setDate(5, sv.getNgaySinh());
            ps.setString(6, sv.getQueQuan());
            ps.setString(7, sv.getMaPhong());
            ps.setDate(8, sv.getNgayDangKy());
            ps.setDate(9, sv.getNgayHetHan());
            ps.setBoolean(10, sv.isDaRoi());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Cập nhật thông tin sinh viên (kể cả đăng ký phòng)
    public boolean update(SinhVien sv) {
        String sql = "UPDATE SINHVIEN SET hoTen=?, gioiTinh=?, email=?, ngaySinh=?, queQuan=?, maPhong=?, ngayDangKy=?, ngayHetHan=?, daRoi=? WHERE maSV=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getHoTen());
            ps.setString(2, sv.getGioiTinh());
            ps.setString(3, sv.getEmail());
            ps.setDate(4, sv.getNgaySinh());
            ps.setString(5, sv.getQueQuan());
            ps.setString(6, sv.getMaPhong());
            ps.setDate(7, sv.getNgayDangKy());
            ps.setDate(8, sv.getNgayHetHan());
            ps.setBoolean(9, sv.isDaRoi());
            ps.setString(10, sv.getMaSV());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Xóa mềm sinh viên (đánh dấu daRoi=1, xóa thông tin phòng)
    public boolean xoaMem(String maSV) {
        String sql = "UPDATE SINHVIEN SET daRoi = 1, maPhong = NULL, ngayDangKy = NULL, ngayHetHan = NULL WHERE maSV = ? AND daRoi = 0";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Xóa cứng (không dùng trong ứng dụng, chỉ để test)
    public boolean deleteHard(String maSV) {
        String sql = "DELETE FROM SINHVIEN WHERE maSV = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    
    private SinhVien mapResultSetToSinhVien(ResultSet rs) throws SQLException {
        SinhVien sv = new SinhVien();
        sv.setMaSV(rs.getString("maSV"));
        sv.setHoTen(rs.getString("hoTen"));
        sv.setGioiTinh(rs.getString("gioiTinh"));
        sv.setEmail(rs.getString("email"));
        sv.setNgaySinh(rs.getDate("ngaySinh"));
        sv.setQueQuan(rs.getString("queQuan"));
        sv.setMaPhong(rs.getString("maPhong"));
        sv.setNgayDangKy(rs.getDate("ngayDangKy"));
        sv.setNgayHetHan(rs.getDate("ngayHetHan"));
        sv.setDaRoi(rs.getBoolean("daRoi"));
        return sv;
    }
}