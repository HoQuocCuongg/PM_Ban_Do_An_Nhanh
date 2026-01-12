package buoi4; 
import java.awt.event.*; 
import javax.swing.*; 
/** 
* 
* @author hqCuongg 
*/ 
public class Buoi4_Bai7 extends JFrame{ 
public Buoi4_Bai7 (){ 
     JPanel pn = new JPanel(); 
        pn.setLayout(new BoxLayout(pn, BoxLayout.Y_AXIS)); 
        pn.setBorder(BorderFactory.createTitledBorder("Lựa chọn HĐH yêu thích:")); 
        //Cretae JRadionButton 
        JRadioButton rdLinux = new JRadioButton("Linux"); 
        JRadioButton rdWindows = new JRadioButton("Windows"); 
        JRadioButton rdMacOS = new JRadioButton("MacOS"); 
        //Gom nhom 3 RadioButton vao ButtonGroup 
        ButtonGroup bgr = new ButtonGroup(); 
        bgr.add(rdLinux); 
        bgr.add(rdWindows); 
        bgr.add(rdMacOS); 
        //DANG KY LANG NGHE SU KIEN CHO CAC JRadioButton 
        ActionListener listener = new ActionListener(){ 
            @Override 
            public void actionPerformed(ActionEvent e) { 
                if(e.getSource() == rdLinux){ 
                    JOptionPane.showMessageDialog(null,  
                            "Linux được chọn"); 
                }if(e.getSource() == rdWindows){ 
                    JOptionPane.showMessageDialog(null,  
                            "Windows được chọn"); 
                }if(e.getSource() == rdMacOS){ 
                    JOptionPane.showMessageDialog(null,  
                            "MacOS được chọn"); 
                } 
            } 
        }; 
        rdLinux.addActionListener(listener); 
        rdWindows.addActionListener(listener); 
        rdMacOS.addActionListener(listener); 
        //Add the 3 RadioButton into the panel 
        pn.add(rdLinux); 
        pn.add(rdWindows); 
        pn.add(rdMacOS); 
        // 
        this.add(pn); 
    } 
    public void showWindow(){ 
        setTitle("btdTrinh-Demo JRadio Môn học lựa chọn"); 
        setSize(400, 150); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        setLocationRelativeTo(null); 
        setVisible(true);         
    } 
    public static void main(String[] args) { 
        new Buoi4_Bai7().showWindow(); 
    } 
} 