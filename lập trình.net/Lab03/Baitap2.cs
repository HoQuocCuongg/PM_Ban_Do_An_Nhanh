using System;
using System.Windows.Forms;

namespace Lab03
{
    public partial class Baitap2 : Form
    {
        public Baitap2()
        {
            InitializeComponent();
        }

        private int USCLN(int a, int b)
        {
            a = Math.Abs(a);
            b = Math.Abs(b);
            while (b != 0)
            {
                int r = a % b;
                a = b;
                b = r;
            }
            return a;
        }

        private int BSCNN(int a, int b)
        {
            return Math.Abs(a * b) / USCLN(a, b);
        }

        private bool LayDuLieu(out int a, out int b)
        {
            a = 0;
            b = 0;

            if (txtA.Text == "" || txtB.Text == "")
            {
                MessageBox.Show("Vui lòng nhập đầy đủ hai số!");
                return false;
            }

            if (!int.TryParse(txtA.Text, out a) || !int.TryParse(txtB.Text, out b))
            {
                MessageBox.Show("Dữ liệu nhập phải là số nguyên!");
                return false;
            }

            return true;
        }

        private void btnTim_Click(object sender, EventArgs e)
        {
            int a, b;
            if (LayDuLieu(out a, out b))
            {
                if (radUSCLN.Checked)
                    textBox1.Text = USCLN(a, b).ToString();
                else
                    textBox1.Text = BSCNN(a, b).ToString();
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            txtA.Text = "";
            txtB.Text = "";
            textBox1.Text = "";
            txtA.Focus();
        }

        private void btnThoat_Click(object sender, EventArgs e)
        {
            DialogResult kq = MessageBox.Show(
                "Bạn có chắc chắn muốn thoát không?",
                "Xác nhận",
                MessageBoxButtons.YesNo,
                MessageBoxIcon.Question);

            if (kq == DialogResult.Yes)
                Close();
        }

        private void groupBox1_Enter(object sender, EventArgs e) { }
        private void groupBox2_Enter(object sender, EventArgs e) { }
        private void radioButton1_CheckedChanged(object sender, EventArgs e) { }
    }
}
