package model;

public class TaiKhoan {
    private String username;
    private String password;
    private String role;   // "SINHVIEN" hoặc "NHANVIEN"
    private String maSV;   // chỉ có giá trị nếu role = SINHVIEN, có thể null

    public TaiKhoan() {}

    public TaiKhoan(String username, String password, String role, String maSV) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.maSV = maSV;
    }

    // Getter & Setter
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    @Override
    public String toString() {
        return "TaiKhoan{" + "username=" + username + ", role=" + role + ", maSV=" + maSV + '}';
    }
}