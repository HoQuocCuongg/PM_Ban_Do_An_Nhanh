package com.mycompany.vdcauhoi;

import javax.swing.*;
import java.awt.*;

public class Vidu_GridBagLayout {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Chọn bài tập để chạy");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ==== BUTTON MỞ BÀI 1 ====
        gbc.gridx = 0; gbc.gridy = 0;
        JButton btn1 = new JButton("Chạy Baitap2");
        btn1.addActionListener(e -> Baitap2.main(null));
        frame.add(btn1, gbc);

        // ==== BUTTON MỞ BÀI 1.1 ====
        gbc.gridy = 1;
        JButton btn2 = new JButton("Chạy Baitap2_1");
        btn2.addActionListener(e -> Baitap2_1.main(null));
        frame.add(btn2, gbc);

        // ==== BUTTON MỞ BÀI 2 ====
        gbc.gridy = 2;
        JButton btn3 = new JButton("Chạy Baitap2_2");
        btn3.addActionListener(e -> Baitap2_2.main(null));
        frame.add(btn3, gbc);

        // ==== BUTTON MỞ BÀI 3 ====
        gbc.gridy = 3;
        JButton btn4 = new JButton("Chạy Baitap2_3");
        btn4.addActionListener(e -> Baitap2_3.main(null));
        frame.add(btn4, gbc);

        // ==== BUTTON MỞ BÀI 4 ====
        gbc.gridy = 4;
        JButton btn5 = new JButton("Chạy Baitap2_4");
        btn5.addActionListener(e -> Baitap2_4.main(null));
        frame.add(btn5, gbc);

        // ==== BUTTON MỞ BÀI 5 ====
        gbc.gridy = 5;
        JButton btn6 = new JButton("Chạy Baitap2_5");
        btn6.addActionListener(e -> Baitap2_5.main(null));
        frame.add(btn6, gbc);

        // ==== BUTTON MỞ BÀI 6 ====
        gbc.gridy = 6;
        JButton btn7 = new JButton("Chạy Baitap2_6");
        btn7.addActionListener(e -> Baitap2_6.main(null));
        frame.add(btn7, gbc);

        frame.setVisible(true);
    }
}
