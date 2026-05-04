/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package view.nhanvien;
import service.SinhVienService;
import service.PhongService;
import model.SinhVien;
import model.Phong;
import model.DayNha;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import javax.swing.DefaultComboBoxModel;
import java.sql.Date;
import java.util.List;

public class DangKyPhongPanel extends javax.swing.JPanel {

private SinhVienService sinhVienService;
private PhongService phongService;
private DefaultTableModel tableModel;
private SinhVien currentSinhVien; // lưu sinh viên đang tìm
    public DangKyPhongPanel() {
        initComponents();
        setOpaque(false);
        sinhVienService = new SinhVienService();
        phongService = new PhongService();

        // Thiết lập model cho JComboBox thời gian
        DefaultComboBoxModel<String> modelThoiGian = new DefaultComboBoxModel<>();
        modelThoiGian.addElement("3");
        modelThoiGian.addElement("6");
        modelThoiGian.addElement("9");
        modelThoiGian.addElement("12");
        cboThoiGian.setModel(modelThoiGian);

        // Tạo model cho bảng thông tin sinh viên
        String[] columns = {"Mã SV", "Họ tên", "Giới tính", "Email", "Ngày sinh", "Quê quán"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableThongTin.setModel(tableModel);

        // Load danh sách dãy nhà
        loadDayNha();

        // Sự kiện chọn dãy -> load phòng
        cboDayNha.addActionListener(e -> loadPhongTheoDay());
        // Sự kiện chọn phòng -> hiển thị giá
        cboPhong.addActionListener(e -> hienThiGia());
        // Sự kiện chọn thời gian -> tính lại tổng tiền
        cboThoiGian.addActionListener(e -> tinhGia());

        btnTim.addActionListener(e -> timSinhVien());
        btnXacNhan.addActionListener(e -> btnXacNhanActionPerformed(null));
    }
     private void timSinhVien() {
        String maSV = txtMaSV.getText().trim();
        if (maSV.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mã sinh viên!");
            return;
        }
        currentSinhVien = sinhVienService.timTheoMaSV(maSV);
        tableModel.setRowCount(0);
        if (currentSinhVien != null) {
            if (currentSinhVien.getMaPhong() != null) {
                JOptionPane.showMessageDialog(this, "Sinh viên này đã có phòng: " + currentSinhVien.getMaPhong());
                return;
            }
            Object[] row = {
                currentSinhVien.getMaSV(),
                currentSinhVien.getHoTen(),
                currentSinhVien.getGioiTinh(),
                currentSinhVien.getEmail(),
                currentSinhVien.getNgaySinh(),
                currentSinhVien.getQueQuan()
            };
            tableModel.addRow(row);
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy sinh viên hoặc sinh viên đã bị xóa!");
        }
    }
    private void tinhGia() {
    String maPhong = (String) cboPhong.getSelectedItem();
    if (maPhong == null) {
        lblGiaTien.setText("0");
        return;
    }
    Phong p = phongService.timPhongTheoMa(maPhong);
    if (p == null) return;
    int thang = Integer.parseInt(cboThoiGian.getSelectedItem().toString());
    double tong = p.getGiaPhongThang() * thang;
    lblGiaTien.setText(tong + " VNĐ");
}
    private void loadDayNha() {
        List<DayNha> dayNhaList = phongService.getAllDayNha();
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (DayNha dn : dayNhaList) {
            model.addElement(dn.getTenDay());
        }
        cboDayNha.setModel(model);
        if (model.getSize() > 0) loadPhongTheoDay();
    }
 private void loadPhongTheoDay() {
        String tenDay = (String) cboDayNha.getSelectedItem();
        if (tenDay == null) return;
        List<Phong> phongList = phongService.getPhongTheoDay(tenDay);
        DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
        for (Phong p : phongList) {
            if (p.getSoSVHienTai() < p.getSucChua()) {
                model.addElement(p.getMaPhong());
            }
        }
        cboPhong.setModel(model);
        hienThiGia();
    }
   private void hienThiGia() {
        String maPhong = (String) cboPhong.getSelectedItem();
        if (maPhong != null) {
            Phong p = phongService.timPhongTheoMa(maPhong);
            if (p != null) {
                lblGiaTien.setText(p.getGiaPhongThang() + " VNĐ / tháng");
            } else {
                lblGiaTien.setText("0 VNĐ");
            }
        } else {
            lblGiaTien.setText("0 VNĐ");
        }
        tinhGia();
    }


private void enableControls(boolean enable) {
    cboDayNha.setEnabled(enable);
    cboPhong.setEnabled(enable);
    cboThoiGian.setEnabled(enable);
    btnXacNhan.setEnabled(enable);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtMaSV = new javax.swing.JTextField();
        btnTim = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableThongTin = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        cboDayNha = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cboPhong = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        cboThoiGian = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        lblGiaTien = new javax.swing.JLabel();
        btnXacNhan = new javax.swing.JButton();

        setOpaque(false);
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Mã sinh viên:");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 90, 20));

        txtMaSV.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMaSVActionPerformed(evt);
            }
        });
        add(txtMaSV, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 50, 80, -1));

        btnTim.setText("Lấy thông tin");
        btnTim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimActionPerformed(evt);
            }
        });
        add(btnTim, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 50, -1, -1));

        tableThongTin.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tableThongTin);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 490, 80));

        jLabel2.setText("Chọn dãy nhà:");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 180, 100, 20));

        cboDayNha.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        add(cboDayNha, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 180, -1, -1));

        jLabel3.setText("Chọn phòng:");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 90, 20));

        cboPhong.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        add(cboPhong, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 210, -1, -1));

        jLabel4.setText("Thời gian ở (tháng):");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 250, 120, 20));

        cboThoiGian.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        add(cboThoiGian, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 250, -1, -1));

        jLabel5.setText("Giá tiền:");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, -1, -1));
        add(lblGiaTien, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 290, 80, 20));

        btnXacNhan.setText("Xác nhận đăng ký");
        btnXacNhan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXacNhanActionPerformed(evt);
            }
        });
        add(btnXacNhan, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 290, -1, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaSVActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMaSVActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMaSVActionPerformed

    private void btnTimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimActionPerformed
        String maSV = txtMaSV.getText().trim();
    if (maSV.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Nhập mã sinh viên!");
        return;
    }
    currentSinhVien = sinhVienService.timTheoMaSV(maSV);
    if (currentSinhVien == null) {
        JOptionPane.showMessageDialog(this, "Không tìm thấy sinh viên hoặc đã bị xóa!");
        tableModel.setRowCount(0);
        enableControls(false);
        return;
    }
    if (currentSinhVien.getMaPhong() != null) {
        JOptionPane.showMessageDialog(this, "Sinh viên đã có phòng: " + currentSinhVien.getMaPhong());
        enableControls(false);
        return;
    }
    // Hiển thị thông tin lên bảng
    tableModel.setRowCount(0);
    Object[] row = {
        currentSinhVien.getMaSV(),
        currentSinhVien.getHoTen(),
        currentSinhVien.getGioiTinh(),
        currentSinhVien.getEmail(),
        currentSinhVien.getNgaySinh(),
        currentSinhVien.getQueQuan()
    };
    tableModel.addRow(row);
    enableControls(true);
    loadPhongTheoDay(); // load phòng trống theo dãy mặc định
    }//GEN-LAST:event_btnTimActionPerformed

    private void btnXacNhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXacNhanActionPerformed
       if (currentSinhVien == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng tìm sinh viên trước!");
            return;
        }
        String maPhong = (String) cboPhong.getSelectedItem();
        if (maPhong == null) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn phòng!");
            return;
        }
        int thoiGian;
        try {
            thoiGian = Integer.parseInt((String) cboThoiGian.getSelectedItem());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn thời gian ở!");
            return;
        }
        Date ngayDangKy = new Date(System.currentTimeMillis());
        boolean success = sinhVienService.dangKyPhong(currentSinhVien.getMaSV(), maPhong, thoiGian, ngayDangKy);
        if (success) {
            JOptionPane.showMessageDialog(this, "Đăng ký phòng thành công!");
            txtMaSV.setText("");
            tableModel.setRowCount(0);
            currentSinhVien = null;
            loadPhongTheoDay();
        } else {
            JOptionPane.showMessageDialog(this, "Đăng ký thất bại! Kiểm tra lại thông tin.");
        }
    
    }//GEN-LAST:event_btnXacNhanActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnTim;
    private javax.swing.JButton btnXacNhan;
    private javax.swing.JComboBox<String> cboDayNha;
    private javax.swing.JComboBox<String> cboPhong;
    private javax.swing.JComboBox<String> cboThoiGian;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblGiaTien;
    private javax.swing.JTable tableThongTin;
    private javax.swing.JTextField txtMaSV;
    // End of variables declaration//GEN-END:variables
}
