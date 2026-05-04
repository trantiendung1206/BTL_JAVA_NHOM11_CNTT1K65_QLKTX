package service;

import dao.SinhVienDAO;
import dao.PhongDAO;
import model.SinhVien;
import java.sql.Date;
import java.util.Calendar;
import java.util.List;

public class SinhVienService {
    private SinhVienDAO sinhVienDAO = new SinhVienDAO();
    private PhongDAO phongDAO = new PhongDAO();
    
    // Lấy danh sách sinh viên chưa xóa
    public List<SinhVien> getAllSinhVien() {
        return sinhVienDAO.findAll();
    }
    
    // Tìm sinh viên theo mã
    public SinhVien timTheoMaSV(String maSV) {
        return sinhVienDAO.timTheoMaSV(maSV);
    }
    
    // Xóa mềm sinh viên
    public boolean xoaSinhVien(String maSV) {
        // Kiểm tra sinh viên tồn tại
        SinhVien sv = sinhVienDAO.findByMaSV(maSV);
        if (sv == null || sv.isDaRoi()) {
            return false;
        }
        // Xóa mềm (trigger sẽ tự cập nhật số lượng phòng)
        return sinhVienDAO.xoaMem(maSV);
    }
    
    // Đăng ký phòng cho sinh viên
    public boolean dangKyPhong(String maSV, String maPhong, int thoiGianThang, Date ngayDangKy) {
        SinhVien sv = sinhVienDAO.findByMaSV(maSV);
        if (sv == null || sv.isDaRoi() || sv.getMaPhong() != null) {
            return false; // không tồn tại hoặc đã có phòng
        }
        // Kiểm tra phòng còn chỗ
        var phong = phongDAO.findByMaPhong(maPhong);
        if (phong == null || phong.getSoSVHienTai() >= phong.getSucChua()) {
            return false;
        }
        // Tính ngày hết hạn
        Calendar cal = Calendar.getInstance();
        cal.setTime(ngayDangKy);
        cal.add(Calendar.MONTH, thoiGianThang);
        Date ngayHetHan = new Date(cal.getTimeInMillis());
        
        sv.setMaPhong(maPhong);
        sv.setNgayDangKy(ngayDangKy);
        sv.setNgayHetHan(ngayHetHan);
        boolean updated = sinhVienDAO.update(sv);
        if (updated) {
            // Cập nhật số lượng phòng (trigger đã làm nhưng nếu trigger không chạy thì tự cập nhật)
            // Ở đây trigger đã được cài, nên không cần làm thêm.
        }
        return updated;
    }
    
}