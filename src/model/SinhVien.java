package model;

import java.sql.Date;

public class SinhVien {
    private String maSV;
    private String hoTen;
    private String gioiTinh;
    private String email;
    private Date ngaySinh;
    private String queQuan;
    private String maPhong;   // có thể null
    private Date ngayDangKy;
    private Date ngayHetHan;
    private boolean daRoi;     // 0: chưa rời, 1: đã rời (xóa mềm)

    public SinhVien() {}

    public SinhVien(String maSV, String hoTen, String gioiTinh, String email, Date ngaySinh,
                    String queQuan, String maPhong, Date ngayDangKy, Date ngayHetHan, boolean daRoi) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.email = email;
        this.ngaySinh = ngaySinh;
        this.queQuan = queQuan;
        this.maPhong = maPhong;
        this.ngayDangKy = ngayDangKy;
        this.ngayHetHan = ngayHetHan;
        this.daRoi = daRoi;
    }

    // Getter & Setter
    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getGioiTinh() { return gioiTinh; }
    public void setGioiTinh(String gioiTinh) { this.gioiTinh = gioiTinh; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Date getNgaySinh() { return ngaySinh; }
    public void setNgaySinh(Date ngaySinh) { this.ngaySinh = ngaySinh; }
    public String getQueQuan() { return queQuan; }
    public void setQueQuan(String queQuan) { this.queQuan = queQuan; }
    public String getMaPhong() { return maPhong; }
    public void setMaPhong(String maPhong) { this.maPhong = maPhong; }
    public Date getNgayDangKy() { return ngayDangKy; }
    public void setNgayDangKy(Date ngayDangKy) { this.ngayDangKy = ngayDangKy; }
    public Date getNgayHetHan() { return ngayHetHan; }
    public void setNgayHetHan(Date ngayHetHan) { this.ngayHetHan = ngayHetHan; }
    public boolean isDaRoi() { return daRoi; }
    public void setDaRoi(boolean daRoi) { this.daRoi = daRoi; }
}