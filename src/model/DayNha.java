package model;

public class DayNha {
    private String tenDay;
    private String moTa;

    public DayNha() {}

    public DayNha(String tenDay, String moTa) {
        this.tenDay = tenDay;
        this.moTa = moTa;
    }

    // Getter & Setter
    public String getTenDay() { return tenDay; }
    public void setTenDay(String tenDay) { this.tenDay = tenDay; }
    public String getMoTa() { return moTa; }
    public void setMoTa(String moTa) { this.moTa = moTa; }
}