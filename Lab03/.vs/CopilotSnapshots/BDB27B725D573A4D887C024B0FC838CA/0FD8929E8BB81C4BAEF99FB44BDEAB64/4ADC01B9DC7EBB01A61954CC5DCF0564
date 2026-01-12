using System;
using System.Windows.Forms;

namespace Lab03
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private bool TryGetTwoInputs(out double a, out double b)
        {
            a = 0; b = 0;
            bool okA = double.TryParse(txtSon.Text, out a);
            bool okB = double.TryParse(txtSom.Text, out b);
            return okA && okB;
        }

        private bool TryGetSingleInput(out double a)
        {
            a = 0;
            return double.TryParse(txtSon.Text, out a);
        }

        private void btCong_Click(object sender, EventArgs e)
        {
            if (!TryGetTwoInputs(out double a, out double b))
            {
                txtKetqua.Text = "Giá trị không hợp lệ";
                return;
            }
            txtKetqua.Text = (a + b).ToString();
        }

        private void btTru_Click_1(object sender, EventArgs e)
        {
            if (!TryGetTwoInputs(out double a, out double b))
            {
                txtKetqua.Text = "Giá trị không hợp lệ";
                return;
            }
            txtKetqua.Text = (a - b).ToString();
        }

        private void btNhan_Click(object sender, EventArgs e)
        {
            if (!TryGetTwoInputs(out double a, out double b))
            {
                txtKetqua.Text = "Giá trị không hợp lệ";
                return;
            }
            txtKetqua.Text = (a * b).ToString();
        }

        private void btChia_Click(object sender, EventArgs e)
        {
            if (!TryGetTwoInputs(out double a, out double b))
            {
                txtKetqua.Text = "Giá trị không hợp lệ";
                return;
            }
            if (b == 0)
            {
                txtKetqua.Text = "Không thể chia 0";
                return;
            }
            txtKetqua.Text = (a / b).ToString();
        }

        private void btBinh_Click(object sender, EventArgs e)
        {
            if (!TryGetSingleInput(out double a))
            {
                txtKetqua.Text = "Giá trị không hợp lệ";
                return;
            }
            txtKetqua.Text = (a * a).ToString();
        }

        private void btLap_Click(object sender, EventArgs e)
        {
            if (!TryGetSingleInput(out double a))
            {
                txtKetqua.Text = "Giá trị không hợp lệ";
                return;
            }
            txtKetqua.Text = (a * a * a).ToString();
        }

        private void btBinhChiaLap_Click(object sender, EventArgs e)
        {
            if (!TryGetSingleInput(out double a))
            {
                txtKetqua.Text = "Giá trị không hợp lệ";
                return;
            }
            if (a == 0)
            {
                txtKetqua.Text = "Không thể chia cho 0";
                return;
            }
            double result = Math.Pow(a, 2) / Math.Pow(a, 3); // == 1/a
            txtKetqua.Text = result.ToString();
        }

        private void btCan3_Click(object sender, EventArgs e)
        {
            if (!TryGetTwoInputs(out double a, out double b))
            {
                txtKetqua.Text = "Giá trị không hợp lệ";
                return;
            }
            Func<double, double> cbrt = x => Math.Sign(x) * Math.Pow(Math.Abs(x), 1.0 / 3.0);
            double r1 = cbrt(a);
            double r2 = cbrt(b);
            txtKetqua.Text = string.Format("√³({0}) = {1}, √³({2}) = {3}", a, r1, b, r2);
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

        private void label1_Click(object sender, EventArgs e)
        {
        }
    }
}
