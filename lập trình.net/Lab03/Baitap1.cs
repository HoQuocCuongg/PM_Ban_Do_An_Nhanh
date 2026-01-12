using System;
using System.Windows.Forms;

namespace Lab03
{
    public partial class Baitap1 : Form
    {
        public Baitap1()
        {
            InitializeComponent();
        }

        private bool LayDuLieu(out int n, out int m)
        {
            n = 0;
            m = 0;

            if (txtSon.Text == "" || txtSom.Text == "")
            {
                MessageBox.Show("Vui lòng nhập đầy đủ số n và m!");
                return false;
            }

            if (int.TryParse(txtSon.Text, out n) == false || int.TryParse(txtSom.Text, out m) == false)
            {
                MessageBox.Show("Dữ liệu nhập phải là số nguyên!");
                return false;
            }

            return true;
        }

        private void btCong_Click(object sender, EventArgs e)
        {
            int n, m;
            if (LayDuLieu(out n, out m))
            {
                int Tong = n + m;
                txtKetqua.Text = Tong.ToString();
            }
        }

        private void btTru_Click(object sender, EventArgs e)
        {
            int n, m;
            if (LayDuLieu(out n, out m))
            {
                int Hieu = n - m;
                txtKetqua.Text = Hieu.ToString();
            }
        }

        private void btNhan_Click(object sender, EventArgs e)
        {
            int n, m;
            if (LayDuLieu(out n, out m))
            {
                long Tich = (long)n * m;
                txtKetqua.Text = Tich.ToString();
            }
        }

        private void btChia_Click(object sender, EventArgs e)
        {
            int n, m;
            if (LayDuLieu(out n, out m))
            {
                if (m == 0)
                {
                    MessageBox.Show("Không thể chia cho 0!");
                }
                else
                {
                    double Thuong = (double)n / m;
                    txtKetqua.Text = Thuong.ToString();
                }
            }
        }

        private void btXoa_Click(object sender, EventArgs e)
        {
            txtSon.Text = "";
            txtSom.Text = "";
            txtKetqua.Text = "";
            txtSon.Focus();
        }

        private void btThoat_Click(object sender, EventArgs e)
        {
            Close();
        }

        private void Form1_Load(object sender, EventArgs e)
        {
        }
    }
}
