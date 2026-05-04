package service;

import dao.HoaDonDAO;
import dao.ThamSoDAO;
import model.HoaDon;
import java.sql.Date;
import java.util.List;

public class ThanhToanService {
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private ThamSoDAO thamSoDAO = new ThamSoDAO();
    
    // Lấy danh sách hóa đơn của sinh viên
    public List<HoaDon> getHoaDonTheoSinhVien(String maSV) {
        return hoaDonDAO.findByMaSV(maSV);
    }
    
    // Lấy hóa đơn chưa thanh toán
    public List<HoaDon> getHoaDonChuaThanhToan(String maSV) {
        return hoaDonDAO.findUnpaidByMaSV(maSV);
    }
    
    // Thanh toán hóa đơn
    public boolean thanhToan(int maHD) {
        return hoaDonDAO.updateThanhToan(maHD, new Date(System.currentTimeMillis()));
    }
    
    // Tạo hóa đơn cho tháng (thường gọi định kỳ)
    public boolean taoHoaDonThang(int thang, int nam) {
        return hoaDonDAO.taoHoaDonChoThang(thang, nam);
    }
    
    // Lấy tiền dịch vụ cố định
    public double getTienDichVu() {
        return thamSoDAO.getGiaTri("TIEN_DIEN_NUOC");
    }
}