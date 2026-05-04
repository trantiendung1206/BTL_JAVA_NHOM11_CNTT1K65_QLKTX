package utils;

import java.util.regex.Pattern;

public class ValidationUtils {
    
    // Kiểm tra email hợp lệ
    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.compile(regex).matcher(email).matches();
    }
    
    // Kiểm tra chuỗi không rỗng
    public static boolean isNotEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }
    
    // Kiểm tra mã sinh viên (ví dụ: bắt đầu bằng SV và 3 số)
    public static boolean isValidMaSV(String maSV) {
        return maSV != null && maSV.matches("^SV\\d{3}$");
    }
    
    // Kiểm tra username (chữ, số, dấu gạch dưới, 3-20 ký tự)
    public static boolean isValidUsername(String username) {
        return username != null && username.matches("^[a-zA-Z0-9_]{3,20}$");
    }
    
    // Kiểm tra mật khẩu (ít nhất 3 ký tự)
    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 3;
    }
}