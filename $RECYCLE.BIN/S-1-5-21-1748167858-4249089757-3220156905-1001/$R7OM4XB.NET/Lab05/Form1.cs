using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Lab05
{
    public partial class Form1 : Form
    {
        private int selectedIndex = -1; // track selected item index in ListView

        public Form1()
        {
            InitializeComponent();

            // wire events
            this.lsvNhanVien.SelectedIndexChanged += lsvNhanVien_SelectedIndexChanged;
            this.Load += frmNhanVien_Load;
        }

        private void frmNhanVien_Load(object sender, EventArgs e)
        {
            // populate sample items for cboBangCap
            cboBangCap.Items.Clear();
            cboBangCap.Items.AddRange(new object[] { "Trung cấp", "Cao đẳng", "Cử nhân", "Thạc sĩ", "Tiến sĩ" });
            if (cboBangCap.Items.Count > 0) cboBangCap.SelectedIndex = 0;
        }

        private void btnThem_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrWhiteSpace(txtHoTen.Text))
            {
                MessageBox.Show("Họ tên không được để trống.", "Lỗi", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            var lvi = new ListViewItem(txtHoTen.Text.Trim());
            lvi.SubItems.Add(dtpNgaySinh.Value.ToShortDateString());
            lvi.SubItems.Add(txtDienThoai.Text.Trim());
            lvi.SubItems.Add(txtDiaChi.Text.Trim());
            lvi.SubItems.Add(cboBangCap.SelectedItem != null ? cboBangCap.SelectedItem.ToString() : string.Empty);

            lsvNhanVien.Items.Add(lvi);
            ClearInputs();
        }

        private void btnXoa_Click(object sender, EventArgs e)
        {
            if (lsvNhanVien.SelectedItems.Count == 0)
            {
                MessageBox.Show("Vui lòng chọn một dòng để xóa.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }

            if (MessageBox.Show("Bạn có chắc muốn xóa bản ghi này?", "Xác nhận", MessageBoxButtons.YesNo, MessageBoxIcon.Question) == DialogResult.Yes)
            {
                lsvNhanVien.Items.Remove(lsvNhanVien.SelectedItems[0]);
                ClearInputs();
                selectedIndex = -1;
            }
        }

        // Sửa: load selected item into inputs for editing
        private void btnSua_Click(object sender, EventArgs e)
        {
            if (lsvNhanVien.SelectedItems.Count == 0)
            {
                MessageBox.Show("Vui lòng chọn một dòng để sửa.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }

            selectedIndex = lsvNhanVien.SelectedItems[0].Index;
            var itm = lsvNhanVien.SelectedItems[0];
            txtHoTen.Text = itm.SubItems[0].Text;

            DateTime dt;
            if (DateTime.TryParse(itm.SubItems[1].Text, out dt))
                dtpNgaySinh.Value = dt;

            txtDienThoai.Text = itm.SubItems[2].Text;
            txtDiaChi.Text = itm.SubItems[3].Text;

            var bangcap = itm.SubItems.Count > 4 ? itm.SubItems[4].Text : string.Empty;
            if (!string.IsNullOrEmpty(bangcap))
            {
                var idx = cboBangCap.FindStringExact(bangcap);
                if (idx >= 0) cboBangCap.SelectedIndex = idx;
                else
                {
                    cboBangCap.Items.Add(bangcap);
                    cboBangCap.SelectedItem = bangcap;
                }
            }
        }

        // Cập nhật: apply changes to the selected item
        private void btnCapNhat_Click(object sender, EventArgs e)
        {
            if (selectedIndex < 0 || selectedIndex >= lsvNhanVien.Items.Count)
            {
                MessageBox.Show("Không có dòng nào đang được chỉnh sửa.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }

            var itm = lsvNhanVien.Items[selectedIndex];
            itm.SubItems[0].Text = txtHoTen.Text.Trim();
            itm.SubItems[1].Text = dtpNgaySinh.Value.ToShortDateString();
            itm.SubItems[2].Text = txtDienThoai.Text.Trim();
            itm.SubItems[3].Text = txtDiaChi.Text.Trim();
            itm.SubItems[4].Text = cboBangCap.SelectedItem != null ? cboBangCap.SelectedItem.ToString() : string.Empty;

            ClearInputs();
            selectedIndex = -1;
        }

        private void btnHuy_Click(object sender, EventArgs e)
        {
            ClearInputs();
            selectedIndex = -1;
            lsvNhanVien.SelectedItems.Clear();
        }

        private void btnThoat_Click(object sender, EventArgs e)
        {
            this.Close();
        }

        private void lsvNhanVien_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (lsvNhanVien.SelectedItems.Count == 0)
                return;

            var itm = lsvNhanVien.SelectedItems[0];
            txtHoTen.Text = itm.SubItems[0].Text;

            DateTime dt;
            if (DateTime.TryParse(itm.SubItems[1].Text, out dt))
                dtpNgaySinh.Value = dt;

            txtDienThoai.Text = itm.SubItems[2].Text;
            txtDiaChi.Text = itm.SubItems[3].Text;

            var bangcap = itm.SubItems.Count > 4 ? itm.SubItems[4].Text : string.Empty;
            if (!string.IsNullOrEmpty(bangcap))
            {
                var idx = cboBangCap.FindStringExact(bangcap);
                if (idx >= 0) cboBangCap.SelectedIndex = idx;
            }

            selectedIndex = itm.Index;
        }

        private void ClearInputs()
        {
            txtHoTen.Text = string.Empty;
            txtDiaChi.Text = string.Empty;
            txtDienThoai.Text = string.Empty;
            dtpNgaySinh.Value = DateTime.Today;
            if (cboBangCap.Items.Count > 0) cboBangCap.SelectedIndex = 0;
        }
    }
}
