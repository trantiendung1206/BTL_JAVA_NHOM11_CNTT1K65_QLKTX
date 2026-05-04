package model;

public class NhanVien {
    private String maNV;
    private String hoTen;
    private String username;   // tài khoản liên kết

    public NhanVien() {}

    public NhanVien(String maNV, String hoTen, String username) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.username = username;
    }

    // Getter & Setter
    public String getMaNV() { return maNV; }
    public void setMaNV(String maNV) { this.maNV = maNV; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}