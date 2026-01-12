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
    public partial class frmSinhvien : Form
    {
        public frmSinhvien()
        {
            InitializeComponent();
        }

        private void btCapnhat_Click(object sender, EventArgs e)
        {
            var name = (txtHoten.Text ?? string.Empty).Trim();
            if (name.Length == 0)
            {
                txtHoten.Focus();
                return;
            }

            lstBandau.Items.Add(name);
            txtHoten.Text = "";
            txtHoten.Focus();
        }

        private static void MoveSelectedItems(ListBox from, ListBox to)
        {
            if (from.SelectedItems.Count == 0)
            {
                return;
            }

            foreach (var item in from.SelectedItems)
            {
                to.Items.Add(item);
            }

            for (var i = from.SelectedIndices.Count - 1; i >= 0; i--)
            {
                from.Items.RemoveAt(from.SelectedIndices[i]);
            }
        }

        private static void MoveAllItems(ListBox from, ListBox to)
        {
            if (from.Items.Count == 0)
            {
                return;
            }

            foreach (var item in from.Items)
            {
                to.Items.Add(item);
            }

            from.Items.Clear();
        }

        private void btTraisangphai_Click(object sender, EventArgs e)
        {
            MoveSelectedItems(lstBandau, lstKetqua);
        }

        private void btPhaisangtrai_Click(object sender, EventArgs e)
        {
            MoveSelectedItems(lstKetqua, lstBandau);
        }

        private void btTatcatraisangphai_Click(object sender, EventArgs e)
        {
            MoveAllItems(lstBandau, lstKetqua);
        }

        private void btTatcaphaisangtrai_Click(object sender, EventArgs e)
        {
            MoveAllItems(lstKetqua, lstBandau);
        }

        private void btXoa_Click(object sender, EventArgs e)
        {
            if (lstBandau.SelectedIndices.Count == 0)
            {
                return;
            }

            for (var i = lstBandau.SelectedIndices.Count - 1; i >= 0; i--)
            {
                lstBandau.Items.RemoveAt(lstBandau.SelectedIndices[i]);
            }
        }

        private void btKettuc_Click(object sender, EventArgs e)
        {
            Close();
        }

        private void lstBandau_SelectedIndexChanged(object sender, EventArgs e)
        {

        }
    }
}
