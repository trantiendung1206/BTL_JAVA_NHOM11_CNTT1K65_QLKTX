package model;

import java.sql.Date;

public class CSVC {
    private int id;
    private String maPhong;
    private String tenVatTu;
    private Date ngayThem;
    private String tinhTrang;

    public CSVC() {}

    public CSVC(int id, String maPhong, String tenVatTu, Date ngayThem, String tinhTrang) {
        this.id = id;
        this.maPhong = maPhong;
        this.tenVatTu = tenVatTu;
        this.ngayThem = ngayThem;
        this.tinhTrang = tinhTrang;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMaPhong() { return maPhong; }
    public void setMaPhong(String maPhong) { this.maPhong = maPhong; }
    public String getTenVatTu() { return tenVatTu; }
    public void setTenVatTu(String tenVatTu) { this.tenVatTu = tenVatTu; }
    public Date getNgayThem() { return ngayThem; }
    public void setNgayThem(Date ngayThem) { this.ngayThem = ngayThem; }
    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }
}