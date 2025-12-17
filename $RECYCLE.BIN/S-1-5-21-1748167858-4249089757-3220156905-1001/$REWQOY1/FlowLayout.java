package buoi2;

import javax.swing.*;
import java.awt.*;

public class FlowLayout extends JFrame {

    public FlowLayout() {
        setTitle("FlowLayout Demo");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Dùng FlowLayout (mặc định là CENTER)
        setLayout(new FlowLayout());

        // Thêm các button theo đúng thứ tự
        add(new JButton("Button 1"));
        add(new JButton("Button 2"));
        add(new JButton("Button 3"));
        add(new JButton("Button 4"));
        add(new JButton("Button 5"));

        setVisible(true);
    }

    public static void main(String[] args) {
        new FlowLayout();
    }
}