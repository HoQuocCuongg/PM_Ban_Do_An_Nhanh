using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Bai2
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void Form1_Load(object sender, EventArgs e)
        {

        }

        private void button1_Click(object sender, EventArgs e)
        {
            if (txtA.Text == "" || txtB.Text == "")
            {
                MessageBox.Show("Vui lòng nhập đủ A và B", "Thông báo");
                return;
            }

            try
            {
                int a = int.Parse(txtA.Text);
                int b = int.Parse(txtB.Text);
                int ketQua = 0;

                // 2. Kiểm tra xem người dùng chọn USCLN hay BSCNN
                if (radUSCLN.Checked == true)
                {
                    ketQua = TimUSCLN(a, b);
                }
                else // Trường hợp chọn BSCNN
                {
                    ketQua = TimBSCNN(a, b);
                }

                // 3. Hiển thị kết quả
                txtKetQua.Text = ketQua.ToString();
            }
            catch (FormatException)
            {
                MessageBox.Show("Vui lòng chỉ nhập số nguyên!", "Lỗi nhập liệu");
            }
        }
        private int TimUSCLN(int a, int b)
        {
            a = Math.Abs(a); // Lấy trị tuyệt đối để tránh số âm
            b = Math.Abs(b);

            while (b != 0)
            {
                int temp = b;
                b = a % b;
                a = temp;
            }
            return a;
        }
        private int TimBSCNN(int a, int b)
        {
            if (a == 0 || b == 0) return 0; // BSCNN của 0 là 0
            int uscln = TimUSCLN(a, b);
            return Math.Abs(a * b) / uscln;
        }

        private void btBoQua_Click(object sender, EventArgs e)
        {
            txtA.Text = "";
            txtB.Text = "";
            txtKetQua.Text = "";
            radUSCLN.Checked = true; // Đặt lại mặc định
            txtA.Focus(); // Đưa con trỏ chuột về ô A
        }

        private void rdUCLN_CheckedChanged(object sender, EventArgs e)
        {

        }

        private void btThoat_Click(object sender, EventArgs e)
        {
            if (MessageBox.Show("Bạn có muốn thoát không?", "Xác nhận", MessageBoxButtons.YesNo) == DialogResult.Yes)
            {
                Close();
            }
        }

        private void radBSCNN_CheckedChanged(object sender, EventArgs e)
        {

        }
    }
}
