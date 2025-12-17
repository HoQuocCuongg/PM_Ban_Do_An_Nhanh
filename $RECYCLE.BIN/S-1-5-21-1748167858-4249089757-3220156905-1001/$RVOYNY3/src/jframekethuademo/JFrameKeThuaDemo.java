package jframekethuademo;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class JFrameKeThuaDemo extends JFrame {

    public JFrameKeThuaDemo() {
        setTitle("Hồ Quốc Cường");
        setSize(500, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel lb = new JLabel("Đây là Label");
        add(lb);

        setVisible(true);
    }

    public static void main(String[] args) {
        new JFrameKeThuaDemo();
    }
}