package service;

import dao.DayNhaDAO;
import dao.PhongDAO;
import model.DayNha;
import model.Phong;
import java.util.List;

public class PhongService {
    private PhongDAO phongDAO = new PhongDAO();
    private DayNhaDAO dayNhaDAO = new DayNhaDAO();
    
    public List<DayNha> getAllDayNha() {
        return dayNhaDAO.findAll();
    }
    
    public List<Phong> getPhongTheoDay(String tenDay) {
        return phongDAO.findByTenDay(tenDay);
    }
    
    public List<Phong> getAllPhong() {
        return phongDAO.findAll();
    }
    
    public boolean themPhong(Phong p) {
        // Kiểm tra mã phòng đã tồn tại
        if (phongDAO.findByMaPhong(p.getMaPhong()) != null) {
            return false;
        }
        p.setSoSVHienTai(0);
        return phongDAO.insert(p);
    }
    
    public boolean suaPhong(Phong p) {
        return phongDAO.update(p);
    }
    
    public boolean xoaPhong(String maPhong) {
        // Kiểm tra còn sinh viên không
        if (phongDAO.hasSinhVien(maPhong)) {
            return false; // không thể xóa
        }
        return phongDAO.delete(maPhong);
    }
    
    
    public Phong timPhongTheoMa(String maPhong) {
        return phongDAO.findByMaPhong(maPhong);
    }
}