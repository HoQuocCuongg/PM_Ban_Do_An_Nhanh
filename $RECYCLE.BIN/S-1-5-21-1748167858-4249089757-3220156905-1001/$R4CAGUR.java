package buoi05;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

public class CongTruNhanChia extends JFrame {

    JButton btnGiai, btnXoa, btnThoat;
    Font ft;

    public CongTruNhanChia() {
        addControls();
    }

    public void showWindows() {
        setTitle("nnloi-demo Cộng-Trừ-Nhân-Chia");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CongTruNhanChia().showWindows();
    }

    private void addControls() {
        Container con = getContentPane();

// ================= TIÊU ĐỀ =================
        JPanel pnBorder = new JPanel(new BorderLayout());

        JPanel pnNorth = new JPanel();
        JLabel lblTitle = new JLabel("Cộng Trừ Nhân Chia");
        lblTitle.setForeground(Color.BLUE);
        ft = new Font("Arial", Font.BOLD, 25);
        lblTitle.setFont(ft);
        pnNorth.add(lblTitle);
        pnBorder.add(pnNorth, BorderLayout.NORTH);

// ================= TÁC VỤ =================
        JPanel pnWest = new JPanel();
        pnWest.setLayout(new BoxLayout(pnWest, BoxLayout.Y_AXIS));

        btnGiai = new JButton("Giải");
        btnXoa = new JButton("Xóa");
        btnThoat = new JButton("Thoát");

        btnGiai.setFont(new Font("Arial", Font.BOLD, 14));
        btnXoa.setFont(new Font("Arial", Font.BOLD, 14));
        btnThoat.setFont(new Font("Arial", Font.BOLD, 14));

        pnWest.add(btnGiai);
        pnWest.add(Box.createVerticalStrut(10));
        pnWest.add(btnXoa);
        pnWest.add(Box.createVerticalStrut(10));
        pnWest.add(btnThoat);

        Border westBorder = BorderFactory.createLineBorder(Color.RED);
        TitledBorder westTitle = new TitledBorder(westBorder, "Chọn tác vụ");
        westTitle.setTitleColor(Color.BLUE);
        pnWest.setBorder(westTitle);
        pnWest.setBackground(Color.LIGHT_GRAY);

        pnBorder.add(pnWest, BorderLayout.WEST);

// ================= NHẬP LIỆU =================
        JPanel pnCenter = new JPanel();
        pnCenter.setLayout(new BoxLayout(pnCenter, BoxLayout.Y_AXIS));
        Border centerBorder = BorderFactory.createLineBorder(Color.RED);
        TitledBorder centerTitle = new TitledBorder(centerBorder, "Nhập 2 số a và b");
        centerTitle.setTitleColor(Color.BLUE);
        pnCenter.setBorder(centerTitle);

        JPanel pna = new JPanel();
        JLabel lbla = new JLabel("Nhập a:");
        JTextField txta = new JTextField(15);
        pna.add(lbla);
        pna.add(txta);

        JPanel pnb = new JPanel();
        JLabel lblb = new JLabel("Nhập b:");
        JTextField txtb = new JTextField(15);
        pnb.add(lblb);
        pnb.add(txtb);

        pnCenter.add(pna);
        pnCenter.add(pnb);

// ================= PHÉP TOÁN =================
        JPanel pnpheptoan = new JPanel(new GridLayout(2, 2));
        pnpheptoan.setBorder(
                new TitledBorder(BorderFactory.createLineBorder(Color.BLACK), "Chọn phép toán")
        );

        JRadioButton radCong = new JRadioButton("Cộng");
        JRadioButton radTru = new JRadioButton("Trừ");
        JRadioButton radNhan = new JRadioButton("Nhân");
        JRadioButton radChia = new JRadioButton("Chia");

        ButtonGroup group = new ButtonGroup();
        group.add(radCong);
        group.add(radTru);
        group.add(radNhan);
        group.add(radChia);

        pnpheptoan.add(radCong);
        pnpheptoan.add(radTru);
        pnpheptoan.add(radNhan);
        pnpheptoan.add(radChia);

        pnCenter.add(pnpheptoan);

// ================= KẾT QUẢ =================
        JPanel pnkq = new JPanel();
        JLabel lblkq = new JLabel("Kết quả:");
        JTextField txtkq = new JTextField(15);
        txtkq.setEditable(false);
        pnkq.add(lblkq);
        pnkq.add(txtkq);
        pnCenter.add(pnkq);

        pnBorder.add(pnCenter, BorderLayout.CENTER);

// ================= SỰ KIỆN =================
        btnThoat.addActionListener(e -> {
            int ret = JOptionPane.showConfirmDialog(
                    this, "Muốn thoát hả?", "Thoát",
                    JOptionPane.YES_NO_OPTION
            );
            if (ret == JOptionPane.YES_OPTION) System.exit(0);
        });

        btnXoa.addActionListener(e -> {
            txta.setText("");
            txtb.setText("");
            txtkq.setText("");
            txta.requestFocus();
        });

        btnGiai.addActionListener(e -> {
            double a, b;

            try {
                a = Double.parseDouble(txta.getText());
                b = Double.parseDouble(txtb.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        "Vui lòng nhập số hợp lệ!",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (!radCong.isSelected() && !radTru.isSelected()
                    && !radNhan.isSelected() && !radChia.isSelected()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Vui lòng chọn phép toán!",
                        "Thiếu thao tác",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            if (radChia.isSelected() && b == 0) {
                JOptionPane.showMessageDialog(
                        this,
                        "Không thể chia cho 0!",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            double kq = 0;
            if (radCong.isSelected()) kq = a + b;
            else if (radTru.isSelected()) kq = a - b;
            else if (radNhan.isSelected()) kq = a * b;
            else kq = a / b;

            txtkq.setText(String.valueOf(kq));
        });

        con.add(pnBorder);
    }
}
