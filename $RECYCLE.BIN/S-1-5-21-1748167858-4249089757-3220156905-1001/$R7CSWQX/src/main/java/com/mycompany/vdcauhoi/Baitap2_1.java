package com.mycompany.vdcauhoi;

import javax.swing.*;

public class Baitap2_1 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("BoxLayout");
        Box box = Box.createVerticalBox();

        box.add(new JButton("Button 1"));
        box.add(new JButton("Button 2"));
        box.add(new JButton("Button 3"));

        frame.add(box);

        frame.setSize(200,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
