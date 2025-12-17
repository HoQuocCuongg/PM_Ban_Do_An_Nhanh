package buoi2;

import java.awt.*;
import javax.swing.*;

public class GridLayout extends JFrame {

    public GridLayout() {
        setTitle("GridLayout Demo");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 3 hàng, 2 cột → các ô bằng nhau
        setLayout(new GridLayout(3, 2));

        // Thêm các nút (sẽ tự chia đều)
        add(new JButton("Button 1"));
        add(new JButton("Button 2"));
        add(new JButton("Button 3"));
        add(new JButton("Button 4"));
        add(new JButton("Button 5"));
        add(new JButton("Button 6"));

        setVisible(true);
    }

    public static void main(String[] args) {
        new GridLayout();
    }
}
