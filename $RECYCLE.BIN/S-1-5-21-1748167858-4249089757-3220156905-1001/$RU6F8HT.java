package buoi05;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

/**
 * 
 * @author hoquo
 */
public class BorderJTextAreaCheckBoxRadio extends JFrame {

    JTextField txtTen;
    JTextArea txtDiaChi;
    JButton btnOK, btnCanel, btnRefesh;
    JCheckBox chkDiBoi, chkDiXemPhim, chkKhac;
    JRadioButton radNam, radNu, radChuaXacDinh;
    ButtonGroup groupGioiTinh;

    public BorderJTextAreaCheckBoxRadio() {
        addControls();
        addEvents();
    }

    public void showWindows() {
        setTitle("hoquo-demo Border & JTextArea CheckBox Radio");
        setSize(450, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new BorderJTextAreaCheckBoxRadio().showWindows();
    }

    private void addControls() {
        Container con = getContentPane();
        JPanel pnMain = new JPanel();
        pnMain.setLayout(new BoxLayout(pnMain, BoxLayout.Y_AXIS));
        con.add(pnMain);

        // ===== THÔNG TIN =====
        JPanel pnThongTin = new JPanel();
        pnThongTin.setLayout(new BoxLayout(pnThongTin, BoxLayout.Y_AXIS));

        JPanel pnTen = new JPanel(new FlowLayout());
        JLabel lblTen = new JLabel("Nhập tên:");
        txtTen = new JTextField(15);
        pnTen.add(lblTen);
        pnTen.add(txtTen);
        pnThongTin.add(pnTen);

        JPanel pnDiaChi = new JPanel(new FlowLayout());
        JLabel lblDiaChi = new JLabel("Địa chỉ:");
        txtDiaChi = new JTextArea(3, 15);
        txtDiaChi.setLineWrap(true);
        txtDiaChi.setWrapStyleWord(true);
        JScrollPane sc = new JScrollPane(txtDiaChi);
        pnDiaChi.add(lblDiaChi);
        pnDiaChi.add(sc);
        pnThongTin.add(pnDiaChi);

        Border border = BorderFactory.createLineBorder(Color.BLUE);
        TitledBorder title = new TitledBorder(border, "Thông tin");
        pnThongTin.setBorder(title);

        pnMain.add(pnThongTin);

        // ===== SỞ THÍCH & GIỚI TÍNH =====
        JPanel pnSTGT = new JPanel(new GridLayout(1, 2));

        JPanel pnSoThich = new JPanel();
        pnSoThich.setLayout(new BoxLayout(pnSoThich, BoxLayout.Y_AXIS));
        pnSoThich.setBorder(new TitledBorder("Sở thích"));

        chkDiBoi = new JCheckBox("Đi bơi");
        chkDiXemPhim = new JCheckBox("Đi xem phim");
        chkKhac = new JCheckBox("Khác");

        pnSoThich.add(chkDiBoi);
        pnSoThich.add(chkDiXemPhim);
        pnSoThich.add(chkKhac);

        JPanel pnGioiTinh = new JPanel();
        pnGioiTinh.setLayout(new BoxLayout(pnGioiTinh, BoxLayout.Y_AXIS));
        pnGioiTinh.setBorder(new TitledBorder("Giới tính"));

        radNam = new JRadioButton("Nam");
        radNu = new JRadioButton("Nữ");
        radChuaXacDinh = new JRadioButton("Chưa xác định", true);

        groupGioiTinh = new ButtonGroup();
        groupGioiTinh.add(radNam);
        groupGioiTinh.add(radNu);
        groupGioiTinh.add(radChuaXacDinh);

        pnGioiTinh.add(radNam);
        pnGioiTinh.add(radNu);
        pnGioiTinh.add(radChuaXacDinh);

        pnSTGT.add(pnSoThich);
        pnSTGT.add(pnGioiTinh);

        pnMain.add(pnSTGT);

        // ===== BUTTON =====
        JPanel pnBtn = new JPanel();
        btnOK = new JButton("OK");
        btnRefesh = new JButton("Refresh");
        btnCanel = new JButton("Cancel");

        pnBtn.add(btnOK);
        pnBtn.add(btnRefesh);
        pnBtn.add(btnCanel);

        pnMain.add(pnBtn);
    }

    private void addEvents() {

        btnOK.addActionListener(e -> {
            String msg = "";
            msg += "Họ tên: " + txtTen.getText() + "\n";
            msg += "Địa chỉ: " + txtDiaChi.getText() + "\n";

            msg += "Sở thích: ";
            if (chkDiBoi.isSelected()) msg += "Đi bơi ";
            if (chkDiXemPhim.isSelected()) msg += "Đi xem phim ";
            if (chkKhac.isSelected()) msg += "Khác ";
            msg += "\n";

            msg += "Giới tính: ";
            if (radNam.isSelected()) msg += "Nam";
            else if (radNu.isSelected()) msg += "Nữ";
            else msg += "Chưa xác định";

            JOptionPane.showMessageDialog(this, msg);
        });

        btnRefesh.addActionListener(e -> {
            txtTen.setText("");
            txtDiaChi.setText("");
            chkDiBoi.setSelected(false);
            chkDiXemPhim.setSelected(false);
            chkKhac.setSelected(false);
            radChuaXacDinh.setSelected(true);
        });

        btnCanel.addActionListener(e -> System.exit(0));
    }
}
