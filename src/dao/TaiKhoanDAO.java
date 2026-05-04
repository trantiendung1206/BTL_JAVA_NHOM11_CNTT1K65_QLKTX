package dao;

import model.TaiKhoan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaiKhoanDAO {
    
public TaiKhoan findByUsername(String username) {
    String sql = "SELECT * FROM TAIKHOAN WHERE username = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, username);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            TaiKhoan tk = new TaiKhoan();
            tk.setUsername(rs.getString("username"));
            tk.setPassword(rs.getString("password"));
            tk.setRole(rs.getString("role"));
            tk.setMaSV(rs.getString("maSV"));
            return tk;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}
    
    // Kiểm tra đăng nhập
    public TaiKhoan checkLogin(String username, String password) {
        String sql = "SELECT * FROM TAIKHOAN WHERE username = ? AND password = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToTaiKhoan(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
public boolean registerStudent(String username, String maSV, String password) {
    // Kiểm tra sinh viên tồn tại và chưa có tài khoản
    String checkSql = "SELECT * FROM SINHVIEN WHERE maSV = ? AND NOT EXISTS (SELECT 1 FROM TAIKHOAN WHERE maSV = ?)";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(checkSql)) {
        ps.setString(1, maSV);
        ps.setString(2, maSV);
        try (ResultSet rs = ps.executeQuery()) {
            if (!rs.next()) return false;
        }
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }

    // Thêm tài khoản
    String insertSql = "INSERT INTO TAIKHOAN (username, password, role, maSV) VALUES (?, ?, 'SINHVIEN', ?)";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(insertSql)) {
        ps.setString(1, username);
        ps.setString(2, password);
        ps.setString(3, maSV);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}
    
    // Thêm tài khoản (dùng cho nhân viên)
    public boolean insert(TaiKhoan tk) {
        String sql = "INSERT INTO TAIKHOAN (username, password, role, maSV) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tk.getUsername());
            ps.setString(2, tk.getPassword());
            ps.setString(3, tk.getRole());
            ps.setString(4, tk.getMaSV());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Cập nhật mật khẩu
    public boolean updatePassword(String username, String newPassword) {
        String sql = "UPDATE TAIKHOAN SET password = ? WHERE username = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newPassword);
            ps.setString(2, username);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Xóa tài khoản
    public boolean delete(String username) {
        String sql = "DELETE FROM TAIKHOAN WHERE username = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private TaiKhoan mapResultSetToTaiKhoan(ResultSet rs) throws SQLException {
        TaiKhoan tk = new TaiKhoan();
        tk.setUsername(rs.getString("username"));
        tk.setPassword(rs.getString("password"));
        tk.setRole(rs.getString("role"));
        tk.setMaSV(rs.getString("maSV"));
        return tk;
    }
}