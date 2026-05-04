package service;

import dao.CSVCDAO;
import model.CSVC;
import java.sql.Date;
import java.util.List;

public class CSVCDervice {
    private CSVCDAO csvcDAO = new CSVCDAO();
    
    public List<CSVC> getCSVCTheoPhong(String maPhong) {
        return csvcDAO.findByMaPhong(maPhong);
    }
    
    public boolean themCSVC(CSVC csvc) {
        if (csvc.getNgayThem() == null) {
            csvc.setNgayThem(new Date(System.currentTimeMillis()));
        }
        return csvcDAO.insert(csvc);
    }
    
    public boolean suaCSVC(CSVC csvc) {
        return csvcDAO.update(csvc);
    }
    
    public boolean xoaCSVC(int id) {
        return csvcDAO.delete(id);
    }
}