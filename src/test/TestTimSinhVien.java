package test;

import dao.SinhVienDAO;
import model.SinhVien;

public class TestTimSinhVien {
    public static void main(String[] args) {
        SinhVienDAO dao = new SinhVienDAO();
        String maSVCanTim = "SV001"; // thay bằng mã muốn tìm
        SinhVien sv = dao.timTheoMaSV(maSVCanTim);
        if (sv != null) {
            System.out.println("Tìm thấy: " + sv.getMaSV() + " - " + sv.getHoTen());
        } else {
            System.out.println("Không tìm thấy sinh viên có mã " + maSVCanTim);
        }
    }
}