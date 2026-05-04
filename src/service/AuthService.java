package service;

import dao.TaiKhoanDAO;
import model.TaiKhoan;
import utils.PasswordEncoder;

public class AuthService {
    private TaiKhoanDAO taiKhoanDAO = new TaiKhoanDAO();
    
public TaiKhoan login(String username, String rawPassword) {
    TaiKhoan tk = taiKhoanDAO.findByUsername(username);
    if (tk != null) {
        // So sánh plain text (vì mật khẩu trong DB đang là '123')
        if (rawPassword.equals(tk.getPassword())) {
            return tk;
        }
    }
    return null;
}
    
    // Đăng ký (mã hóa mật khẩu trước khi lưu)
public boolean registerStudent(String username, String maSV, String rawPassword) {
    if (taiKhoanDAO.findByUsername(username) != null) {
        System.out.println("Username đã tồn tại: " + username);
        return false;
    }
    String encodedPassword = PasswordEncoder.encode(rawPassword);
    boolean result = taiKhoanDAO.registerStudent(username, maSV, encodedPassword);
    System.out.println("Kết quả đăng ký: " + result);
    return result;
} 
}