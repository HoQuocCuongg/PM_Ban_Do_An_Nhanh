package buoi2;

import javax.swing.*;
import java.awt.*;

public class GroupLayout extends JFrame {

    public GroupLayout() {
        setTitle("GroupLayout");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Tạo panel để đặt GroupLayout
        JPanel panel = new JPanel();
        GroupLayout layout = new GroupLayout(panel);
        panel.setLayout(layout);

        // Tạo nút
        JButton btn1 = new JButton("Button 1");
        JButton btn2 = new JButton("Button 2");
        JButton btn3 = new JButton("Button 3");

        // Tự bật gaps cho panel (cho dễ nhìn)
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        // ==========================
        //  PHẦN NHÓM THEO CHIỀU NGANG
        // ==========================
        layout.setHorizontalGroup(
            layout.createSequentialGroup()      // xếp tuần tự trái → phải
                .addComponent(btn1)
                .addComponent(btn2)
                .addComponent(btn3)
        );

        // ==========================
        //  PHẦN NHÓM THEO CHIỀU DỌC
        // ==========================
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(btn1)
                .addComponent(btn2)
                .addComponent(btn3)
        );

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new GroupLayout();
    }
}