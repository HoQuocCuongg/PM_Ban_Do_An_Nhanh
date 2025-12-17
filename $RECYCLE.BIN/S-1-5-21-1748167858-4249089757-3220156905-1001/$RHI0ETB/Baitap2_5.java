package com.mycompany.vdcauhoi;
import javax.swing.*;

public class Baitap2_5 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("GroupLayout");

        JButton b1 = new JButton("OK");
        JButton b2 = new JButton("Cancel");

        GroupLayout layout = new GroupLayout(frame.getContentPane());
        frame.setLayout(layout);

        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addComponent(b1)
                .addComponent(b2)
        );

        layout.setVerticalGroup(
            layout.createParallelGroup()
                .addComponent(b1)
                .addComponent(b2)
        );

        frame.setSize(300,200);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
