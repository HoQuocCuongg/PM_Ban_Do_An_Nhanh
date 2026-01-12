package buoi05;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import static javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE;
import javax.swing.table.DefaultTableModel;
/**
 * 
 * @author nnloi
 */
public class AccountTable extends JFrame {

    JTextField txtAccNumber, txtAccName, txtAccMoney;
    JButton btnAdd, btnClear, btnExit;
    JTable table;
    DefaultTableModel model;

    public AccountTable() {
        initUI();
        addEvents();
    }

    private void initUI() {
        setTitle("nnloi - Account Table");
        setSize(500, 350);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        Container con = getContentPane();
        con.setLayout(new BorderLayout());

        // ===== PANEL INPUT =====
        JPanel pnInput = new JPanel(new GridLayout(3, 2, 5, 5));

        pnInput.add(new JLabel("Account Number:"));
        txtAccNumber = new JTextField();
        pnInput.add(txtAccNumber);

        pnInput.add(new JLabel("Account Name:"));
        txtAccName = new JTextField();
        pnInput.add(txtAccName);

        pnInput.add(new JLabel("Account Money:"));
        txtAccMoney = new JTextField();
        pnInput.add(txtAccMoney);

        con.add(pnInput, BorderLayout.NORTH);

        // ===== TABLE =====
        String[] columnNames = {"Acc Number", "Acc Name", "Acc Money"};
        model = new DefaultTableModel(columnNames, 0);
        table = new JTable(model);
        JScrollPane sc = new JScrollPane(table);
        con.add(sc, BorderLayout.CENTER);

        // ===== BUTTON =====
        JPanel pnButton = new JPanel();
        btnAdd = new JButton("Add");
        btnClear = new JButton("Clear");
        btnExit = new JButton("Exit");

        pnButton.add(btnAdd);
        pnButton.add(btnClear);
        pnButton.add(btnExit);

        con.add(pnButton, BorderLayout.SOUTH);
    }

    private void addEvents() {

        // ADD
        btnAdd.addActionListener(e -> {
            String accNum = txtAccNumber.getText().trim();
            String accName = txtAccName.getText().trim();
            String accMoney = txtAccMoney.getText().trim();

            if (accNum.isEmpty() || accName.isEmpty() || accMoney.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Vui lòng nhập đầy đủ thông tin!",
                        "Lỗi",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            model.addRow(new Object[]{accNum, accName, accMoney});
        });

        // CLEAR
        btnClear.addActionListener(e -> {
            txtAccNumber.setText("");
            txtAccName.setText("");
            txtAccMoney.setText("");
            txtAccName.requestFocus();
        });

        // EXIT
        btnExit.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Exit!",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        // đóng cửa sổ (X)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                btnExit.doClick();
            }
        });
    }

    public static void main(String[] args) {
        new AccountTable().setVisible(true);
    }
}
