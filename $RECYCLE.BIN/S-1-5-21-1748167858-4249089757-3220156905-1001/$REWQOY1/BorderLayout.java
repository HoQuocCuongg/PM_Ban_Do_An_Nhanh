package buoi2; 

import javax.swing.*;
import java.awt.*;

public class BorderLayout extends JFrame {

    public BorderLAyout {

        setTitle("Demo 7 Layout Java Swing");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Căn giữa màn hình

        JTabbedPane tabbedPane = new JTabbedPane();
    
        tabbedPane.addTab("1. BorderLayout", createBorderLayout());
        add(tabbedPane);
        setVisible(true);
    }

    // --- CÁC HÀM CON TẠO LAYOUT ---

    private JPanel createBorderLayout() {
        JPanel p = new JPanel(new BorderLayout(5, 5));
        p.add(new JButton("North"), BorderLayout.NORTH);
        p.add(new JButton("South"), BorderLayout.SOUTH);
        p.add(new JButton("East"), BorderLayout.EAST);
        p.add(new JButton("West"), BorderLayout.WEST);
        p.add(new JButton("Center"), BorderLayout.CENTER);
        return p;
    }

 

    private JPanel createCardLayout() {
        CardLayout cl = new CardLayout();
        JPanel main = new JPanel(cl);
        JPanel c1 = new JPanel(); c1.setBackground(Color.PINK); c1.add(new JLabel("Card 1"));
        JPanel c2 = new JPanel(); c2.setBackground(Color.CYAN); c2.add(new JLabel("Card 2"));
        main.add(c1, "1"); main.add(c2, "2");
        
        JPanel p = new JPanel(new BorderLayout());
        p.add(main, BorderLayout.CENTER);
        JButton btn = new JButton("Next Card");
        btn.addActionListener(e -> cl.next(main));
        p.add(btn, BorderLayout.SOUTH);
        return p;
    }

    private JPanel createNullLayout() {
        JPanel p = new JPanel(null);
        JButton b = new JButton("Tự do");
        b.setBounds(50, 50, 100, 30);
        p.add(b);
        return p;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BorderLayout());
    }
}