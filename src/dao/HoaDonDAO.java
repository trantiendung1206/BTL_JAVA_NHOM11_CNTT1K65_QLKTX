package dao;

import model.HoaDon;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HoaDonDAO {
    
    // Lấy hóa đơn theo mã SV, tháng, năm
    public HoaDon findByMaSVThangNam(String maSV, int thang, int nam) {
        String sql = "SELECT * FROM HOADON WHERE maSV = ? AND thang = ? AND nam = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            ps.setInt(2, thang);
            ps.setInt(3, nam);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToHoaDon(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    // Lấy danh sách hóa đơn của một sinh viên (sắp xếp mới nhất trước)
    public List<HoaDon> findByMaSV(String maSV) {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HOADON WHERE maSV = ? ORDER BY nam DESC, thang DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToHoaDon(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Lấy hóa đơn chưa thanh toán của một sinh viên
    public List<HoaDon> findUnpaidByMaSV(String maSV) {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM HOADON WHERE maSV = ? AND daThanhToan = 0 ORDER BY nam, thang";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapResultSetToHoaDon(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    // Cập nhật trạng thái thanh toán (đã thanh toán)
    public boolean updateThanhToan(int maHD, Date ngayThanhToan) {
        String sql = "UPDATE HOADON SET daThanhToan = 1, ngayThanhToan = ? WHERE maHD = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, ngayThanhToan);
            ps.setInt(2, maHD);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Tạo hóa đơn (gọi stored procedure)
    public boolean taoHoaDonChoThang(int thang, int nam) {
        String sql = "{call SP_TaoHoaDonChoThang(?, ?)}";
        try (Connection conn = DatabaseConnection.getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setInt(1, thang);
            cs.setInt(2, nam);
            return cs.execute();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    private HoaDon mapResultSetToHoaDon(ResultSet rs) throws SQLException {
        HoaDon hd = new HoaDon();
        hd.setMaHD(rs.getInt("maHD"));
        hd.setMaSV(rs.getString("maSV"));
        hd.setThang(rs.getInt("thang"));
        hd.setNam(rs.getInt("nam"));
        hd.setTienPhong(rs.getDouble("tienPhong"));
        hd.setTienDichVu(rs.getDouble("tienDichVu"));
        hd.setTongTien(rs.getDouble("tongTien"));
        hd.setDaThanhToan(rs.getBoolean("daThanhToan"));
        hd.setNgayThanhToan(rs.getDate("ngayThanhToan"));
        return hd;
    }
}