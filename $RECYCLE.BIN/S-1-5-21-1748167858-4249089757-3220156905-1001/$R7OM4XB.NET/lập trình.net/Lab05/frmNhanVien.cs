using System;
using System.Windows.Forms;

namespace Lab05
{
    public partial class frmNhanVien : Form
    {
        private int _selectedIndex = -1;

        public frmNhanVien()
        {
            InitializeComponent();
        }

        private void frmNhanVien_Load(object sender, EventArgs e)
        {
            cboBangCap.Items.Clear();
            cboBangCap.Items.Add("Trung cấp");
            cboBangCap.Items.Add("Cao đẳng");
            cboBangCap.Items.Add("Đại học");
            if (cboBangCap.Items.Count > 0)
            {
                cboBangCap.SelectedIndex = 0;
            }

            ClearInputs();

        }

        private void btnThem_Click(object sender, EventArgs e)
        {
            if (string.IsNullOrWhiteSpace(txtHoTen.Text))
            {
                MessageBox.Show("Họ tên nhân viên không được rỗng.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                txtHoTen.Focus();
                return;
            }

            ListViewItem lvi = lsvNhanVien.Items.Add(txtHoTen.Text.Trim());
            lvi.SubItems.Add(dtpNgaySinh.Value.ToShortDateString());
            lvi.SubItems.Add(txtDiaChi.Text.Trim());
            lvi.SubItems.Add(txtDienThoai.Text.Trim());

            ClearInputs();
        }

        private void btnXoa_Click(object sender, EventArgs e)
        {
            if (lsvNhanVien.SelectedItems.Count > 0)
            {
                lsvNhanVien.Items.Remove(lsvNhanVien.SelectedItems[0]);
                _selectedIndex = -1;
                ClearInputs();
                return;
            }

            MessageBox.Show("Vui lòng chọn một dòng để xóa.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
        }

        private void btnSua_Click(object sender, EventArgs e)
        {
            UpdateSelectedItem();
        }

        private void btnCapNhat_Click(object sender, EventArgs e)
        {
            UpdateSelectedItem();
        }

        private void btnHuy_Click(object sender, EventArgs e)
        {
            _selectedIndex = -1;
            lsvNhanVien.SelectedItems.Clear();
            ClearInputs();
        }

        private void btnThoat_Click(object sender, EventArgs e)
        {
            Close();
        }

        private void lsvNhanVien_SelectedIndexChanged(object sender, EventArgs e)
        {
            if (lsvNhanVien.SelectedItems.Count > 0)
            {
                _selectedIndex = lsvNhanVien.SelectedItems[0].Index;

                txtHoTen.Text = lsvNhanVien.SelectedItems[0].SubItems[0].Text;
                dtpNgaySinh.Text = lsvNhanVien.SelectedItems[0].SubItems[1].Text;
                txtDiaChi.Text = lsvNhanVien.SelectedItems[0].SubItems[2].Text;
                txtDienThoai.Text = lsvNhanVien.SelectedItems[0].SubItems[3].Text;
                return;
            }

            _selectedIndex = -1;
        }

        private void UpdateSelectedItem()
        {
            if (lsvNhanVien.SelectedItems.Count <= 0)
            {
                MessageBox.Show("Vui lòng chọn một dòng để sửa.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }

            if (string.IsNullOrWhiteSpace(txtHoTen.Text))
            {
                MessageBox.Show("Họ tên nhân viên không được rỗng.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                txtHoTen.Focus();
                return;
            }

            lsvNhanVien.SelectedItems[0].SubItems[0].Text = txtHoTen.Text.Trim();
            lsvNhanVien.SelectedItems[0].SubItems[1].Text = dtpNgaySinh.Value.ToShortDateString();
            lsvNhanVien.SelectedItems[0].SubItems[2].Text = txtDiaChi.Text.Trim();
            lsvNhanVien.SelectedItems[0].SubItems[3].Text = txtDienThoai.Text.Trim();
        }

        private void ClearInputs()
        {
            txtHoTen.Text = string.Empty;
            txtDiaChi.Text = string.Empty;
            txtDienThoai.Text = string.Empty;
            dtpNgaySinh.Value = DateTime.Today;
            if (cboBangCap.Items.Count > 0)
            {
                cboBangCap.SelectedIndex = 0;
            }
        }
    }
}
