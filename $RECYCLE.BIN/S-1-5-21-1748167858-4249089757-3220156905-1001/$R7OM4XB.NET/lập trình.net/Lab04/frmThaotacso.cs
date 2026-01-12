using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Lab04
{
    public partial class frmThaotacso : Form
    {
        public frmThaotacso()
        {
            InitializeComponent();
        }

        private void btCapnhat_Click(object sender, EventArgs e)
        {
            var text = (txtSonguyen.Text ?? string.Empty).Trim();
            if (text.Length == 0)
            {
                txtSonguyen.Focus();
                return;
            }

            if (!int.TryParse(text, out var value))
            {
                errSonguyen.SetError(txtSonguyen, "Vui lòng nhập số nguyên");
                txtSonguyen.Focus();
                return;
            }

            errSonguyen.Clear();
            lstKetqua.Items.Add(value.ToString());
            txtSonguyen.Text = "";
            txtSonguyen.Focus();
        }

        private void btTang2_Click(object sender, EventArgs e)
        {
            var n = lstKetqua.Items.Count;
            for (var i = 0; i < n; i++)
            {
                if (int.TryParse(lstKetqua.Items[i]?.ToString(), out var v))
                {
                    lstKetqua.Items[i] = (v + 2).ToString();
                }
            }
        }

        private void btChonchandau_Click(object sender, EventArgs e)
        {
            var n = lstKetqua.Items.Count;
            lstKetqua.ClearSelected();

            for (var i = 0; i < n; i++)
            {
                if (int.TryParse(lstKetqua.Items[i]?.ToString(), out var v) && (v % 2 == 0))
                {
                    lstKetqua.SelectedIndex = i;
                    break;
                }
            }
        }

        private void btLecuoi_Click(object sender, EventArgs e)
        {
            var n = lstKetqua.Items.Count;
            lstKetqua.ClearSelected();

            for (var i = n - 1; i >= 0; i--)
            {
                if (int.TryParse(lstKetqua.Items[i]?.ToString(), out var v) && (v % 2 != 0))
                {
                    lstKetqua.SelectedIndex = i;
                    break;
                }
            }
        }

        private void btXoaphantudangchon_Click(object sender, EventArgs e)
        {
            for (var i = lstKetqua.SelectedIndices.Count - 1; i >= 0; i--)
            {
                lstKetqua.Items.RemoveAt(lstKetqua.SelectedIndices[i]);
            }
        }

        private void btXoaphantudau_Click(object sender, EventArgs e)
        {
            if (lstKetqua.Items.Count == 0)
            {
                return;
            }

            lstKetqua.Items.RemoveAt(0);
        }

        private void btXoaphantucuoi_Click(object sender, EventArgs e)
        {
            var n = lstKetqua.Items.Count;
            if (n == 0)
            {
                return;
            }

            lstKetqua.Items.RemoveAt(n - 1);
        }

        private void btKettuc_Click(object sender, EventArgs e)
        {
            Close();
        }

        private void txtSonguyen_TextChanged(object sender, EventArgs e)
        {
            var text = (txtSonguyen.Text ?? string.Empty).Trim();
            if (text.Length == 0)
            {
                errSonguyen.Clear();
                return;
            }

            for (var i = 0; i < text.Length; i++)
            {
                if (!char.IsDigit(text[i]))
                {
                    errSonguyen.SetError(txtSonguyen, "Vui lòng nhập số nguyên");
                    return;
                }
            }

            errSonguyen.Clear();
        }

        private void txtSonguyen_KeyPress(object sender, KeyPressEventArgs e)
        {
            if (char.IsControl(e.KeyChar))
            {
                return;
            }

            if (!char.IsDigit(e.KeyChar))
            {
                e.Handled = true;
                errSonguyen.SetError(txtSonguyen, "Vui lòng nhập số nguyên");
            }
        }

        private void txtSonguyen_KeyDown(object sender, KeyEventArgs e)
        {
            if (e.KeyCode == Keys.Enter)
            {
                e.SuppressKeyPress = true;
                btCapnhat_Click(sender, EventArgs.Empty);
            }
        }

        private void frmThaotacso_FormClosing(object sender, FormClosingEventArgs e)
        {
            if (MessageBox.Show("Bạn muốn thoát?", "Thông báo", MessageBoxButtons.YesNo, MessageBoxIcon.Question) == DialogResult.No)
            {
                e.Cancel = true;
            }
        }

        private void lstKetqua_SelectedIndexChanged(object sender, EventArgs e)
        {

        }
    }
}
