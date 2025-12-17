import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class demoSignUpForm extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPassword;
    private JPasswordField txtConfirm;
    private JButton btnSignUp;
    private JButton btnCancel;

    public demoSignUpForm() {
        setTitle("224790_HoQuocCuong-demoSignUpForm");
        setSize(420, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JLabel lblTitle = new JLabel("Sign Up Form", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        formPanel.add(new JLabel("User name:"));
        txtUser = new JTextField();
        formPanel.add(txtUser);

        formPanel.add(new JLabel("Password"));
        txtPassword = new JPasswordField();
        formPanel.add(txtPassword);

        formPanel.add(new JLabel("Confirm Password"));
        txtConfirm = new JPasswordField();
        formPanel.add(txtConfirm);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        btnSignUp = new JButton("SignUp");
        btnCancel = new JButton("Cancel");
        buttonPanel.add(btnSignUp);
        buttonPanel.add(btnCancel);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

        btnSignUp.addActionListener(e -> handleSignUp());
        btnCancel.addActionListener(e -> System.exit(0));
    }

    private void handleSignUp() {
        String user = txtUser.getText().trim();
        String pass = new String(txtPassword.getPassword());
        String confirm = new String(txtConfirm.getPassword());

        if (user.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng nhập đầy đủ thông tin",
                    "Message",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        if (!pass.equals(confirm)) {
            txtPassword.setBackground(Color.YELLOW);
            txtConfirm.setBackground(Color.YELLOW);

            JOptionPane.showMessageDialog(
                    this,
                    "Password không giống nhau",
                    "Message",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Đăng ký thành công!",
                "Message",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new demoSignUpForm().setVisible(true);
        });
    }
}
