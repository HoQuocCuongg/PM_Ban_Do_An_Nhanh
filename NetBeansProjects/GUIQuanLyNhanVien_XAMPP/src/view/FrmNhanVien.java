package view;

import models.NhanVien;
import models.NhanVienDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmNhanVien extends JFrame {

    JTextField txtID = new JTextField();
    JTextField txtName = new JTextField();
    JTextField txtAge = new JTextField();
    JTextField txtPhone = new JTextField();
    JTextField txtAddress = new JTextField();

    JButton btnNew = new JButton("NEW");
    JButton btnSave = new JButton("SAVE");
    JButton btnEdit = new JButton("EDIT");
    JButton btnDelete = new JButton("DEL");
    JButton btnFind = new JButton("FIND");

    JTable table = new JTable();
    DefaultTableModel model;

    NhanVienDAO dao = new NhanVienDAO();

    public FrmNhanVien() {
        setTitle("QUẢN LÝ NHÂN VIÊN");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
        loadTable();
    }

    private void initUI() {
        JPanel pForm = new JPanel(new GridLayout(5, 2, 5, 5));
        pForm.setBorder(BorderFactory.createTitledBorder("Thông tin nhân viên"));

        pForm.add(new JLabel("ID"));
        pForm.add(txtID);
        txtID.setEnabled(false);

        pForm.add(new JLabel("NAME"));
        pForm.add(txtName);

        pForm.add(new JLabel("AGE"));
        pForm.add(txtAge);

        pForm.add(new JLabel("PHONE"));
        pForm.add(txtPhone);

        pForm.add(new JLabel("ADDRESS"));
        pForm.add(txtAddress);

        JPanel pButton = new JPanel(new GridLayout(5, 1, 5, 5));
        pButton.add(btnFind);
        pButton.add(btnNew);
        pButton.add(btnSave);
        pButton.add(btnEdit);
        pButton.add(btnDelete);

        model = new DefaultTableModel(
                new String[]{"ID", "NAME", "AGE", "PHONE", "ADDRESS"}, 0
        );
        table.setModel(model);
        JScrollPane scroll = new JScrollPane(table);

        add(pForm, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(pButton, BorderLayout.EAST);

        // EVENTS
        btnNew.addActionListener(e -> resetForm());

        btnSave.addActionListener(e -> {
            if (!validateForm()) return;
            NhanVien nv = getModel();
            if (dao.add(nv) > 0) {
                loadTable();
                resetForm();
                JOptionPane.showMessageDialog(this, "Thêm thành công");
            }
        });

        btnEdit.addActionListener(e -> {
            if (!validateForm()) return;
            NhanVien nv = getModel();
            nv.setId(Integer.parseInt(txtID.getText()));
            if (dao.update(nv) > 0) {
                loadTable();
                JOptionPane.showMessageDialog(this, "Cập nhật thành công");
            }
        });

        btnDelete.addActionListener(e -> {
            if (txtID.getText().isEmpty()) return;
            int id = Integer.parseInt(txtID.getText());
            if (dao.delete(id) > 0) {
                loadTable();
                resetForm();
                JOptionPane.showMessageDialog(this, "Xóa thành công");
            }
        });

        btnFind.addActionListener(e -> {
            String s = JOptionPane.showInputDialog(this, "Nhập ID cần tìm");
            if (s != null && !s.isEmpty()) {
                NhanVien nv = dao.getNhanVienByID(Integer.parseInt(s));
                if (nv != null) {
                    setModel(nv);
                } else {
                    JOptionPane.showMessageDialog(this, "Không tìm thấy");
                }
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                txtID.setText(model.getValueAt(row, 0).toString());
                txtName.setText(model.getValueAt(row, 1).toString());
                txtAge.setText(model.getValueAt(row, 2).toString());
                txtPhone.setText(model.getValueAt(row, 3).toString());
                txtAddress.setText(model.getValueAt(row, 4).toString());
            }
        });
    }

    private void loadTable() {
        model.setRowCount(0);
        List<NhanVien> list = dao.getAll();
        for (NhanVien nv : list) {
            model.addRow(new Object[]{
                    nv.getId(),
                    nv.getName(),
                    nv.getAge(),
                    nv.getPhone(),
                    nv.getAddress()
            });
        }
    }

    private boolean validateForm() {
        if (txtName.getText().isEmpty()
                || txtAge.getText().isEmpty()
                || txtPhone.getText().isEmpty()
                || txtAddress.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không được để trống");
            return false;
        }
        return true;
    }

    private void resetForm() {
        txtID.setText("");
        txtName.setText("");
        txtAge.setText("");
        txtPhone.setText("");
        txtAddress.setText("");
    }

    private NhanVien getModel() {
        return new NhanVien(
                0,
                txtName.getText(),
                Integer.parseInt(txtAge.getText()),
                txtPhone.getText(),
                txtAddress.getText()
        );
    }

    private void setModel(NhanVien nv) {
        txtID.setText(String.valueOf(nv.getId()));
        txtName.setText(nv.getName());
        txtAge.setText(String.valueOf(nv.getAge()));
        txtPhone.setText(nv.getPhone());
        txtAddress.setText(nv.getAddress());
    }

    public static void main(String[] args) {
        new FrmNhanVien().setVisible(true);
    }
}