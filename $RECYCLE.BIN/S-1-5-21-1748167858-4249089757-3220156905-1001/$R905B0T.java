package buoi4;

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
public class Buoi4_Bai9 extends JFrame {

    // Khai báo các thành phần giao diện
    JTextField txtTen;
    JTextArea txtDiaChi;
    JButton btnOK;

    public Buoi4_Bai9() {
        addControls();
    }

    private void addControls() {
        Container con = getContentPane();
        con.setLayout(new BorderLayout());

        JPanel pnInfo = new JPanel();
        pnInfo.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Border blueBorder = BorderFactory.createLineBorder(Color.BLUE);
        TitledBorder infoBorder = BorderFactory.createTitledBorder(blueBorder, "Thông tin:");
        infoBorder.setTitleColor(Color.RED);
        pnInfo.setBorder(infoBorder);

        gbc.gridx = 0; gbc.gridy = 0;
        pnInfo.add(new JLabel("Nhập tên:"), gbc);
        
        txtTen = new JTextField(20);
        gbc.gridx = 1; gbc.gridy = 0;
        pnInfo.add(txtTen, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        pnInfo.add(new JLabel("Địa Chỉ:"), gbc);

        txtDiaChi = new JTextArea(5, 20);
        txtDiaChi.setLineWrap(true);
        txtDiaChi.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(txtDiaChi);
        gbc.gridx = 1; gbc.gridy = 1;
        pnInfo.add(scroll, gbc);

        con.add(pnInfo, BorderLayout.CENTER);

        JPanel pnButton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnOK = new JButton("OK");
        pnButton.add(btnOK);
        con.add(pnButton, BorderLayout.SOUTH);

        btnOK.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String msg = "Tên: " + txtTen.getText() + "\nĐịa chỉ: " + txtDiaChi.getText();
                JOptionPane.showMessageDialog(null, msg, "Kết quả", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
public void showWindows() {
        setTitle("hoquoccuong-KiemTraNhe");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Buoi4_Bai9().showWindows();
    }
}
