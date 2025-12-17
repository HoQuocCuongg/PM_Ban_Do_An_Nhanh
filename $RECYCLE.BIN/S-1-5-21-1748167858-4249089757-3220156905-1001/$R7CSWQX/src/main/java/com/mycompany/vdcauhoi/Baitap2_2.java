package com.mycompany.vdcauhoi;
import javax.swing.*;
import java.awt.*;

public class Baitap2_2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GridBagLayout");
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridx = 0; gbc.gridy = 0;
        frame.add(new JButton("Button 1"), gbc);

        gbc.gridx = 1; gbc.gridy = 0;
        frame.add(new JButton("Button 2"), gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2; // chiếm 2 cột
        frame.add(new JButton("Big Button"), gbc);

        frame.setSize(300,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
