package buoi2;

import javax.swing.*;
import java.awt.*;

public class GridBagLayout extends JFrame {

    public GridBagLayout() {
        setTitle("GridBagLayout Demo");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Căn lề cho đẹp
        gbc.insets = new Insets(5, 5, 5, 5);

        // Button 1 – ở hàng 0, cột 0
        gbc.gridx = 0;
        gbc.gridy = 0;
        add(new JButton("Button 1"), gbc);

        // Button 2 – ở hàng 0, cột 1
        gbc.gridx = 1;
        gbc.gridy = 0;
        add(new JButton("Button 2"), gbc);

        // Button 3 – chiếm 2 cột
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;   // Gộp 2 cột
        add(new JButton("Button 3 (2 columns)"), gbc);

        // Reset gridwidth
        gbc.gridwidth = 1;

        // Button 4 – hàng 2, cột 0
        gbc.gridx = 0;
        gbc.gridy = 2;
        add(new JButton("Button 4"), gbc);

        // Button 5 – hàng 2, cột 1
        gbc.gridx = 1;
        gbc.gridy = 2;
        add(new JButton("Button 5"), gbc);

        setVisible(true);
    }

    public static void main(String[] args) {
        new GridBagLayout();
    }
}
