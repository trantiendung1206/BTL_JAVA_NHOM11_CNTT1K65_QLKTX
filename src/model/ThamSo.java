package model;

public class ThamSo {
    private String tenThamSo;
    private double giaTri;
    private String ghiChu;

    public ThamSo() {}

    public ThamSo(String tenThamSo, double giaTri, String ghiChu) {
        this.tenThamSo = tenThamSo;
        this.giaTri = giaTri;
        this.ghiChu = ghiChu;
    }

    // Getter & Setter
    public String getTenThamSo() { return tenThamSo; }
    public void setTenThamSo(String tenThamSo) { this.tenThamSo = tenThamSo; }
    public double getGiaTri() { return giaTri; }
    public void setGiaTri(double giaTri) { this.giaTri = giaTri; }
    public String getGhiChu() { return ghiChu; }
    public void setGhiChu(String ghiChu) { this.ghiChu = ghiChu; }
}