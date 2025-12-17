package com.mycompany.vdcauhoi;

import javax.swing.*;

public class Baitap2_6 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("SpringLayout");
        SpringLayout layout = new SpringLayout();
        frame.setLayout(layout);

        JButton btn = new JButton("Click Me");
        frame.add(btn);

        layout.putConstraint(SpringLayout.WEST, btn, 50, SpringLayout.WEST, frame.getContentPane());
        layout.putConstraint(SpringLayout.NORTH, btn, 50, SpringLayout.NORTH, frame.getContentPane());

        frame.setSize(300,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
