package buoi4; 
import java.awt.FlowLayout; 
import java.awt.event.KeyEvent; 
import java.awt.event.KeyListener; 
import javax.swing.JFrame; 
import javax.swing.JTextField; 
import static javax.swing.WindowConstants.EXIT_ON_CLOSE; 
  
/** 
 * 
 * @author hqCuongg
 * 
 */ 
public class Buoi4_Bai5 implements KeyListener{ 
    JFrame frame; 
    JTextField txt; 
     
    public Buoi4_Bai5(){ 
        frame = new JFrame(); 
        frame.setTitle("Xử lý sự kiện trên JTextField"); 
        frame.setLayout(new FlowLayout()); 
        frame.setSize(300, 150); 
        frame.setLocationRelativeTo(null); 
        frame.setResizable(false); 
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE); 
        txt = new JTextField(15); 
        txt.addKeyListener(this); //DK LANG NGHE SU KIEN TU BAN PHIM 
        frame.add(txt); 
        frame.setVisible(true); 
    } 
  
    @Override 
    public void keyTyped(KeyEvent e) {  
    } 
    @Override 
    public void keyPressed(KeyEvent e) { 
        if(e.getKeyChar() >= '0' && e.getKeyChar() <= '9'){ 
            txt.setEditable(true); 
        }else{ 
            txt.setEditable(false); 
        } 
    } 
    @Override 
    public void keyReleased(KeyEvent e) { 
    } 
    public static void main(String[] args) { 
        new Buoi4_Bai5(); 
    } 
  
} 
