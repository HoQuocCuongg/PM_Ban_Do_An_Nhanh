package buoi4; 
import java.awt.Button; 
import java.awt.Color; 
import java.awt.FlowLayout; 
import java.awt.Frame; 
import java.awt.HeadlessException; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.awt.event.WindowAdapter; 
import java.awt.event.WindowEvent; 
  
/** 
 * 
 * @author hqCuongg 
 */ 
public class Buoi4_Bai8 extends Frame implements 
ActionListener{ 
    Button btnRed, btnGreen, btnYellow; 
  
    public Buoi4_Bai8(String title) throws HeadlessException { 
        super(title); 
         
        btnGreen = new Button("Green"); 
        btnYellow = new Button("Yellow"); 
        btnRed = new Button("Red"); 
         
        setLayout(new FlowLayout()); 
        add(btnGreen); 
        add(btnYellow); 
        add(btnRed); 
         
        btnGreen.addActionListener(this); 
        btnYellow.addActionListener(this); 
        btnRed.addActionListener(this); 
    } 
     
    @Override 
    public void actionPerformed(ActionEvent e) { 
        String cmd = e.getActionCommand(); 
        if(cmd.equals("Green")){ 
            setBackground(Color.GREEN); 
        }else if(cmd.equals("Yellow")){ 
            setBackground(Color.YELLOW); 
        }else{ 
            setBackground(Color.RED); 
        } 
    } 
     
    public static void main(String[] args) { 
        Buoi4_Bai8 bai01 = new Buoi4_Bai8("hqCuoongg demo JButton Background"); 
        bai01.setSize(350, 150); 
        //Thiet lap hanh dong nhan nut thoat de tat chuong trinh 
        bai01.addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        System.exit(0);
    }
});

bai01.setVisible(true); // cho phép hiển thị
bai01.setLocationRelativeTo(null);
    }
}