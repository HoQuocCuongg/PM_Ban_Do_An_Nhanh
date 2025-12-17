package Buoi2;
import javax.swing.*;
import java.awt.*;

public class Buoi2 extends JFrame {

    public Buoi2(){
        setTitle("BoxLayout Demo");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Tạo panel dùng BoxLayout theo trục dọc
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Thêm nút
        panel.add(new JButton("Button 1"));
        panel.add(Box.createVerticalStrut(10)); // tạo khoảng cách
        panel.add(new JButton("Button 2"));
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JButton("Button 3"));

        // Gắn panel vào frame
        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Buoi2();
    }
}