package com.mycompany.vdcauhoi;

import javax.swing.*;
import java.awt.*;

public class Baitap2 {
    public static void main(String[] args) {
        // Tạo cửa sổ JFrame với tiêu đề
        JFrame frame = new JFrame("BorderLayout");

        // Thiết lập layout là BorderLayout
        frame.setLayout(new BorderLayout());

        // Thêm các nút vào 5 vùng của BorderLayout
        frame.add(new JButton("North"), BorderLayout.NORTH);
        frame.add(new JButton("South"), BorderLayout.SOUTH);
        frame.add(new JButton("East"), BorderLayout.EAST);
        frame.add(new JButton("West"), BorderLayout.WEST);
        frame.add(new JButton("Center"), BorderLayout.CENTER);

        // Thiết lập kích thước cửa sổ
        frame.setSize(300, 200);

        // Đóng chương trình khi người dùng tắt cửa sổ
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Hiển thị cửa sổ
        frame.setVisible(true);
    }
}