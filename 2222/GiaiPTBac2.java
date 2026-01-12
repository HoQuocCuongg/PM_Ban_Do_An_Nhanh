package buoi05; 
import java.awt.Color; 
import java.awt.Container; 
import java.awt.FlowLayout; 
import java.awt.Font; 
import javax.swing.*; 
import javax.swing.border.Border; 
import javax.swing.border.TitledBorder; 
  
/**
 * 
 * @author nnloi
 */
public class GiaiPTBac2 extends JFrame{ 
    public GiaiPTBac2(){ 
        addControls(); 
    } 
    public void showWindows(){ 
        setTitle("nnloi-demo Giai PT Bac 2"); 
        setSize(400, 350); 
        setDefaultCloseOperation(EXIT_ON_CLOSE); 
        setLocationRelativeTo(null); 
        setVisible(true);         
    } 
     
    public static void main(String[] args) { 
        new GiaiPTBac2().showWindows(); 
    } 
  
    private void addControls() { 
        Container con = getContentPane(); 
        JPanel pnMain = new JPanel(); 
        pnMain.setLayout(new BoxLayout(pnMain, BoxLayout.Y_AXIS)); 
         
        con.add(pnMain); 
//TIEU DE "GIAI PHUONG TRINH BAC 2 
        JPanel pnTitle = new JPanel(); 
        pnTitle.setLayout(new FlowLayout()); 
        JLabel lblTieuDe = new JLabel("GIẢI PHƯƠNG TRÌNH BẬC 2"); 
        lblTieuDe.setForeground(Color.BLUE); 
        Font fontTieuDe = new Font("arial", Font.BOLD, 20); 
        lblTieuDe.setFont(fontTieuDe); 
         
        pnTitle.add(lblTieuDe); 
        pnMain.add(pnTitle); 
//NHAP CAC HE SO A, B, C; 
          
        JPanel pnNhapHeSo = new JPanel(); 
        pnMain.add(pnNhapHeSo); 
 pnNhapHeSo.setLayout(new BoxLayout(pnNhapHeSo, 
BoxLayout.Y_AXIS)); 
         
        //NHAP HE SO A: 
        JPanel pnHeSoA = new JPanel(); 
        pnHeSoA.setLayout(new FlowLayout()); 
        JLabel lblA = new JLabel("HỆ SỐ A: "); 
        JTextField txtA = new JTextField(20); 
  
        pnHeSoA.add(lblA); 
        pnHeSoA.add(txtA); 
        pnNhapHeSo.add(pnHeSoA); 
        pnMain.add(pnNhapHeSo); 
         
        //NHAP HE SO B:  
        JPanel pnHeSoB = new JPanel(); 
        pnHeSoA.setLayout(new FlowLayout()); 
         
        JLabel lblB = new JLabel("HỆ SỐ B: "); 
        JTextField txtB = new JTextField(20); 
  
        pnHeSoB.add(lblB); 
        pnHeSoB.add(txtB); 
        pnNhapHeSo.add(pnHeSoB); 
        pnMain.add(pnNhapHeSo);    
         
        //NHAP HE SO C: 
        JPanel pnHeSoC = new JPanel(); 
        pnHeSoC.setLayout(new FlowLayout()); 
         
        JLabel lblC = new JLabel("HỆ SỐ C: "); 
        JTextField txtC = new JTextField(20); 
  
        pnHeSoC.add(lblC); 
        pnHeSoC.add(txtC); 
        pnNhapHeSo.add(pnHeSoC); 
        pnMain.add(pnNhapHeSo);  
         
        //HIEN THI KET QUA 
        JPanel pnKQ = new JPanel(); 
        pnKQ.setLayout(new FlowLayout()); 
         
        JLabel lblKQ = new JLabel("KẾT QUẢ: "); 
        JTextArea txtKQ = new JTextArea(3, 20); 
        txtKQ.setWrapStyleWord(true); 
        txtKQ.setLineWrap(true); 
        txtKQ.setEditable(false); //Khong cho nhap lieu 
        JScrollPane sc = new JScrollPane(txtKQ, 
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, 
                JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS); 
 pnKQ.add(lblKQ); 
        pnKQ.add(txtKQ); 
        pnNhapHeSo.add(pnKQ); 
        pnMain.add(pnNhapHeSo);  
         
//THIET LAP KHUNG DUONG VIEN CHO PHAN NHAP CAC HE SO A, B, C 
        Border borderThongTin = 
BorderFactory.createLineBorder(Color.BLUE); 
        TitledBorder borderTitleThongtin = new 
TitledBorder(borderThongTin,  
                "NHẬP HỆ A, B, C:"); 
        pnNhapHeSo.setBorder(borderTitleThongtin); 
        borderTitleThongtin.setTitleColor(Color.RED); 
        borderTitleThongtin.setTitleJustification(TitledBorder.LEFT); 
         
//THIET LAP CAC BUTTON XU LY  GIAI, XOATRANG, THOAT 
        JPanel pnButton = new JPanel(); 
        pnMain.add(pnButton); 
        pnNhapHeSo.setLayout(new BoxLayout(pnNhapHeSo, 
BoxLayout.Y_AXIS)); 
        //CAC BUTTON  
        JButton btnGiai = new JButton("GIẢI"); 
        JButton btnXoaTrang = new JButton("XOÁ TRẮNG"); 
        JButton btnThoat = new JButton("THOÁT"); 
         
        pnButton.add(btnGiai); 
        pnButton.add(btnXoaTrang); 
        pnButton.add(btnThoat); 
        pnMain.add(pnButton); 
         
//THIET LAP KHUNG DUONG VIEN CHO PHAN NHAP CAC HE SO A, B, C 
        Border borderButton = 
BorderFactory.createLineBorder(Color.RED); 
        TitledBorder borderTitleButton = new TitledBorder(borderButton,  
                "CHỌN THAO TÁC THỰC HIỆN: "); 
        pnButton.setBorder(borderTitleButton); 
        borderTitleButton.setTitleColor(Color.BLUE); 
        borderTitleButton.setTitleJustification(TitledBorder.LEFT);         
         
    } 
}