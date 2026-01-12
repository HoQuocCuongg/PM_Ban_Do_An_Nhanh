package buoi4;

import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import javax.swing.*; 
/** 
* 
* @author   hqCuongg

*/ 
public class Buoi4 extends JFrame { 
public Buoi4(){ 
Container con = getContentPane(); 
JPanel pn = new JPanel(); 
pn.setLayout(new FlowLayout(FlowLayout.CENTER)); 
//CHUA USERNAME 
JPanel pn1 = new JPanel(); 
JLabel userLabel = new JLabel("USER NAME: ");
JTextField userText = new JTextField(15); 
        pn1.add(userLabel); pn1.add(userText); 
        pn.add(pn1); 
         
        //CHUA PASSWORD 
        JPanel pn2 = new JPanel(); 
        JLabel passLabel = new JLabel("PASSWORD: "); 
        JPasswordField passText = new JPasswordField(15); 
        passText.setEchoChar('*'); //dat ky tu hien thi cho o nhap mat khau 
         
        pn2.add(passLabel); pn2.add(passText); 
        pn.add(pn2); 
        //CHUA BUTTON SIGNIN 
        JPanel pnSingin = new JPanel(); 
        JButton btnSignIn = new JButton("Sign in"); 
         
        pnSingin.add(btnSignIn); 
        pn.add(pnSingin); 
        // 
        con.add(pn); 
        //DANG KY LANG NGHE SU KIEN CLICK VHO BUTTON SIGNIN 
        btnSignIn.addActionListener(new ActionListener() { 
            @Override 
            public void actionPerformed(ActionEvent e) { 
                if(e.getActionCommand().equals("Sign in")){ 
                    String msg = "Bạn vừa nhập username: " + 
userText.getText() 
                            +" ; Và Password: " +  
                            String.valueOf(passText.getPassword()); 
                    JOptionPane.showMessageDialog(null, msg); 
                } 
            } 
        }); 
    } 
    public void showWindows(){ 
        setTitle("224790_HoQuocCuong"); 
        setSize(300, 150); 
        setResizable(false); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null); 
        setVisible(true);             
    } 
    public static void main(String[] args) { 
        new Buoi4().showWindows(); 
    } 
} 
