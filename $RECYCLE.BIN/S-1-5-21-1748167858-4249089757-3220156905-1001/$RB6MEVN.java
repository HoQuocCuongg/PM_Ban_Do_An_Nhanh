package buoi4; 
  
import java.awt.FlowLayout; 
import java.awt.event.ItemEvent; 
import java.awt.event.ItemListener; 
import javax.swing.JComboBox; 
import javax.swing.JFrame; 
import javax.swing.JLabel; 
import static javax.swing.WindowConstants.EXIT_ON_CLOSE; 
  
/** 
 * 
 * @author hqCuongg
 */ 
public class Buoi4_Bai6 extends JFrame implements 
ItemListener{ 
    JFrame frame; 
    JComboBox combo; 
    JLabel label; 
    public Buoi4_Bai6(){ 
        frame = new JFrame(); 
        frame.setTitle("Ví dụ sự kiện trên JComboBox"); 
        frame.setLayout(new FlowLayout()); 
        frame.setSize(350, 150); 
        frame.setLocationRelativeTo(null); 
        frame.setResizable(true); 
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE); 
        String[] list = {"Tỉnh Bạc Liêu", "Tỉnh Cà Mau", "TP Cần Thơ", 
"Tỉnh Vĩnh Long","Tỉnh Sóc Trăng"}; 
         
        combo = new JComboBox(list); 
        combo.addItemListener(this); 
        frame.add(combo); 
         
        label = new JLabel("Hãy chọn một địa phương"); 
        frame.add(label); 
        frame.setVisible(true); 
    } 
    @Override 
    public void itemStateChanged(ItemEvent e) { 
Object selectedItem = 
((JComboBox)(e.getSource())).getSelectedItem(); 
label.setText("Bạn vừa chọn: " + selectedItem.toString()); 
} 
public static void main(String[] args) { 
new Buoi4_Bai6(); 
} 
} 