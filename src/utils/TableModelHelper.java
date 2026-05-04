package utils;

import javax.swing.table.DefaultTableModel;
import java.util.List;

public class TableModelHelper {
    
    // Tạo DefaultTableModel từ danh sách đối tượng và tên cột (dùng Reflection hoặc thủ công)
    // Ở đây tôi để trống vì thường mỗi panel sẽ tự xây dựng model riêng.
    // Bạn có thể dùng lớp này để các phương thức tiện ích chung nếu muốn.
    
    // Ví dụ: xóa hết dòng trong table model
    public static void clearTable(DefaultTableModel model) {
        model.setRowCount(0);
    }
    
    // Thêm một dòng vào model (mảng Object)
    public static void addRow(DefaultTableModel model, Object[] row) {
        model.addRow(row);
    }
}