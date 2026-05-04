package model;

import java.sql.Date;

public class HoaDon {
    private int maHD;
    private String maSV;
    private int thang;
    private int nam;
    private double tienPhong;
    private double tienDichVu;
    private double tongTien;
    private boolean daThanhToan;
    private Date ngayThanhToan;

    public HoaDon() {}

    public HoaDon(int maHD, String maSV, int thang, int nam, double tienPhong, double tienDichVu,
                  double tongTien, boolean daThanhToan, Date ngayThanhToan) {
        this.maHD = maHD;
        this.maSV = maSV;
        this.thang = thang;
        this.nam = nam;
        this.tienPhong = tienPhong;
        this.tienDichVu = tienDichVu;
        this.tongTien = tongTien;
        this.daThanhToan = daThanhToan;
        this.ngayThanhToan = ngayThanhToan;
    }

    // Getter & Setter
    public int getMaHD() { return maHD; }
    public void setMaHD(int maHD) { this.maHD = maHD; }
    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }
    public int getThang() { return thang; }
    public void setThang(int thang) { this.thang = thang; }
    public int getNam() { return nam; }
    public void setNam(int nam) { this.nam = nam; }
    public double getTienPhong() { return tienPhong; }
    public void setTienPhong(double tienPhong) { this.tienPhong = tienPhong; }
    public double getTienDichVu() { return tienDichVu; }
    public void setTienDichVu(double tienDichVu) { this.tienDichVu = tienDichVu; }
    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }
    public boolean isDaThanhToan() { return daThanhToan; }
    public void setDaThanhToan(boolean daThanhToan) { this.daThanhToan = daThanhToan; }
    public Date getNgayThanhToan() { return ngayThanhToan; }
    public void setNgayThanhToan(Date ngayThanhToan) { this.ngayThanhToan = ngayThanhToan; }
}