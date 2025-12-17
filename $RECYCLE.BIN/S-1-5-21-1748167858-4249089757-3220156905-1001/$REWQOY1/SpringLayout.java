package buoi2;

import javax.swing.*;
import java.awt.*;

public class SpringLayout extends JFrame {

    public SpringLayoutDemo() {
        setTitle("SpringLayout Demo");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        SpringLayout layout = new SpringLayout();
        panel.setLayout(layout);

        JButton btn1 = new JButton("Button 1");
        JButton btn2 = new JButton("Button 2");
        JButton btn3 = new JButton("Button 3");

        panel.add(btn1);
        panel.add(btn2);
        panel.add(btn3);

        // ======= Đặt vị trí ========

        // Button 1 cách top 10px, left 10px
        layout.putConstraint(SpringLayout.NORTH, btn1, 10, SpringLayout.NORTH, panel);
        layout.putConstraint(SpringLayout.WEST, btn1, 10, SpringLayout.WEST, panel);

        // Button 2 nằm dưới Button 1, cách 20px
        layout.putConstraint(SpringLayout.NORTH, btn2, 20, SpringLayout.SOUTH, btn1);
        layout.putConstraint(SpringLayout.WEST, btn2, 10, SpringLayout.WEST, panel);

        // Button 3 nằm bên phải Button 1, cách 30px
        layout.putConstraint(SpringLayout.WEST, btn3, 30, SpringLayout.EAST, btn1);
        layout.putConstraint(SpringLayout.NORTH, btn3, 0, SpringLayout.NORTH, btn1);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SpringLayout();
    }
}