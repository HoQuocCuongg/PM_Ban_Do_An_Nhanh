package com.mycompany.vdcauhoi;

import javax.swing.*;
import java.awt.*;

public class Baitap2_3 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("FlowLayout");
        frame.setLayout(new FlowLayout());

        for(int i=1;i<=6;i++){
            frame.add(new JButton("Button " + i));
        }

        frame.setSize(300,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
