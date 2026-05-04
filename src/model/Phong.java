package model;

public class Phong {
    private String maPhong;
    private String tenDay;
    private int sucChua;
    private int soSVHienTai;
    private String tinhTrang;
    private double giaPhongThang;   // kiểu DECIMAL trong SQL -> double

    public Phong() {}

    public Phong(String maPhong, String tenDay, int sucChua, int soSVHienTai, String tinhTrang, double giaPhongThang) {
        this.maPhong = maPhong;
        this.tenDay = tenDay;
        this.sucChua = sucChua;
        this.soSVHienTai = soSVHienTai;
        this.tinhTrang = tinhTrang;
        this.giaPhongThang = giaPhongThang;
    }

    // Getter & Setter
    public String getMaPhong() { return maPhong; }
    public void setMaPhong(String maPhong) { this.maPhong = maPhong; }
    public String getTenDay() { return tenDay; }
    public void setTenDay(String tenDay) { this.tenDay = tenDay; }
    public int getSucChua() { return sucChua; }
    public void setSucChua(int sucChua) { this.sucChua = sucChua; }
    public int getSoSVHienTai() { return soSVHienTai; }
    public void setSoSVHienTai(int soSVHienTai) { this.soSVHienTai = soSVHienTai; }
    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }
    public double getGiaPhongThang() { return giaPhongThang; }
    public void setGiaPhongThang(double giaPhongThang) { this.giaPhongThang = giaPhongThang; }
}