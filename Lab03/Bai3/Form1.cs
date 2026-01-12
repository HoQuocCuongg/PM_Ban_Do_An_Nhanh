using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using System.IO; // Thư viện để xử lý ghi file

namespace Bai3
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void button2_Click(object sender, EventArgs e)
        {

        }

        private void button4_Click(object sender, EventArgs e)
        {

        }

        private void ButtonSo_Click(object sender, EventArgs e)
        {
            Button btn = (Button)sender; 
            txtSecurityCode.Text += btn.Text;
        }


        private void btnThang_Click_1(object sender, EventArgs e)
        {
            string code = txtSecurityCode.Text;
            string group = "";

            // Kiểm tra code bằng switch case theo bảng Access Code
            // Các mã: 1645, 1689, 8345, 9998, 1006, 1008
            switch (code)
            {
                case "1645":
                case "1689":
                    group = "Technicians";
                    break;
                case "8345":
                    group = "Custodians";
                    break;
                case "9998":
                case "1006":
                case "1007": // Bổ sung 1007 vì đề bài gốc thường ghi 1006-1008
                case "1008":
                    group = "Scientists";
                    break;
                default:
                    group = "Restricted Access!"; // Trường hợp sai mã
                    break;
            }

            // Lấy thời gian hiện tại
            string thoiGian = DateTime.Now.ToString("dd/MM/yyyy h:mm:ss tt");

            // Lưu thông tin vào ListBox theo quy định
            if (group == "Restricted Access!")
            {
                // Thất bại: Lưu ngày giờ + thông báo lỗi
                lbxAccessLog.Items.Add(thoiGian + "\t" + group);
            }
            else
            {
                // Thành công: Lưu ngày giờ + tên nhóm
                lbxAccessLog.Items.Add(thoiGian + "\t" + group);
            }
            string noiDungGhi = thoiGian + "\t" + group;

            // 2. Ghi vào file "LogHistory.txt"
            // File này sẽ nằm trong thư mục bin/Debug của dự án
            try
            {
                // AppendAllText: Nếu file chưa có thì tạo mới, nếu có rồi thì ghi nối tiếp vào cuối
                File.AppendAllText("LogHistory.txt", noiDungGhi + Environment.NewLine);
            }
            catch (Exception ex)
            {
                MessageBox.Show("Lỗi ghi file: " + ex.Message);
            }
        }

        private void btnC_Click_1(object sender, EventArgs e)
        {
            txtSecurityCode.Text = "";
        }

        private void Form1_KeyDown(object sender, KeyEventArgs e)
        {
            // Kiểm tra xem phím nào được nhấn
            switch (e.KeyCode)
            {
                // Nhóm phím số bên phải (Numpad)
                case Keys.NumPad0: btn0.PerformClick(); break;
                case Keys.NumPad1: btn1.PerformClick(); break;
                case Keys.NumPad2: btn2.PerformClick(); break;
                case Keys.NumPad3: btn3.PerformClick(); break;
                case Keys.NumPad4: btn4.PerformClick(); break;
                case Keys.NumPad5: btn5.PerformClick(); break;
                case Keys.NumPad6: btn6.PerformClick(); break;
                case Keys.NumPad7: btn7.PerformClick(); break;
                case Keys.NumPad8: btn8.PerformClick(); break;
                case Keys.NumPad9: btn9.PerformClick(); break;

                // Nhóm phím số hàng ngang (D0 - D9)
                case Keys.D0: btn0.PerformClick(); break;
                case Keys.D1: btn1.PerformClick(); break;
                case Keys.D2: btn2.PerformClick(); break;
                case Keys.D3: btn3.PerformClick(); break;
                case Keys.D4: btn4.PerformClick(); break;
                case Keys.D5: btn5.PerformClick(); break;
                case Keys.D6: btn6.PerformClick(); break;
                case Keys.D7: btn7.PerformClick(); break;
                case Keys.D8: btn8.PerformClick(); break;
                case Keys.D9: btn9.PerformClick(); break;

                // Phím Enter -> Gọi nút # (btnEnter)
                case Keys.Enter: btnThang.PerformClick(); break;

                // Phím Backspace hoặc Delete -> Gọi nút C (btnC)
                case Keys.Back:
                case Keys.Delete:
                    btnC.PerformClick();
                    break;
            }
        }

        private void Form1_Load(object sender, EventArgs e)
        {

        }
    }
}
