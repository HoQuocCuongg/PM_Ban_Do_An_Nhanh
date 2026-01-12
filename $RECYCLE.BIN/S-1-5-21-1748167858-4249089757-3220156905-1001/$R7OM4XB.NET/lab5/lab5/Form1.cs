using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace Lab5
{
    public partial class Form1 : Form
    {
        private DataTable tbOrder;

        public Form1()
        {
            InitializeComponent();
            this.btnDelete.Click += BtnDelete_Click;
            this.btnOrder.Click += BtnOrder_Click;

            // create DataTable and bind in Form Load; also build menu buttons at load time
            this.Load += Form1_Load;
        }

        private void Form1_Load(object sender, EventArgs e)
        {
            // create DataTable to hold orders and bind to DataGridView
            tbOrder = new DataTable();
            var colName = tbOrder.Columns.Add("FoodName", typeof(string)); // tên món
            var colQty = tbOrder.Columns.Add("Quantity", typeof(int));   // số lượng

            // set FoodName as primary key so we can use Rows.Find
            colName.Unique = true;
            colName.AllowDBNull = false;
            tbOrder.PrimaryKey = new DataColumn[] { colName };

            // bind DataTable to DataGridView
            this.dgvOrder.Columns.Clear();
            this.dgvOrder.AutoGenerateColumns = true;
            this.dgvOrder.DataSource = tbOrder;

            // set Vietnamese column headers
            this.dgvOrder.Columns["FoodName"].HeaderText = "Món ăn";
            this.dgvOrder.Columns["Quantity"].HeaderText = "Số lượng";

            // Build TableLayoutPanel column/row styles and buttons at runtime (avoid designer-time code)
            try
            {
                this.tlpMenu.ColumnStyles.Clear();
                this.tlpMenu.RowStyles.Clear();
                this.tlpMenu.ColumnCount = 4;
                for (int i = 0; i < 4; i++) this.tlpMenu.ColumnStyles.Add(new ColumnStyle(SizeType.Percent, 25F));
                this.tlpMenu.RowCount = 4;
                for (int r = 0; r < 4; r++) this.tlpMenu.RowStyles.Add(new RowStyle(SizeType.Percent, 25F));

                string[] items = new string[] {
                    "Burger Phô mai Bò","Tôm viên Cola","Pepsi","Coca",
                    "Burger Phô mai Gà","Gà viên Cola","7 up","Lipton",
                    "Burger Phô mai Tôm","Gà rán phần","Cafe","Cam",
                    "Burger Phô mai Cá","Cơm Gà Tender","Khai tây chiên","Khoai nhỏ"
                };

                for (int i = 0; i < items.Length; i++)
                {
                    var b = new Button();
                    b.Text = items[i];
                    b.Margin = new Padding(4);
                    b.Dock = DockStyle.Fill;
                    b.FlatStyle = FlatStyle.Flat;
                    b.BackColor = Color.WhiteSmoke;
                    b.FlatAppearance.BorderSize = 2;
                    b.Font = new Font("Segoe UI", 9F, FontStyle.Regular);

                    // style by groups
                    if (i == 0 || i == 4 || i == 8 || i == 12)
                    {
                        b.ForeColor = Color.DarkRed;
                        b.FlatAppearance.BorderColor = Color.FromArgb(192, 64, 64);
                    }
                    else if (i == 1 || i == 5 || i == 9 || i == 13)
                    {
                        b.ForeColor = Color.DodgerBlue;
                        b.FlatAppearance.BorderColor = Color.DodgerBlue;
                    }
                    else if (i == 14)
                    {
                        b.ForeColor = Color.Green;
                        b.FlatAppearance.BorderColor = Color.Green;
                    }
                    else
                    {
                        b.ForeColor = Color.Red;
                        b.FlatAppearance.BorderColor = Color.Red;
                    }

                    int col = i % 4;
                    int row = i / 4;
                    this.tlpMenu.Controls.Add(b, col, row);
                    b.Click += MenuButton_Click;
                }
            }
            catch
            {
                // ignore designer-time issues
            }
        }

        private void MenuButton_Click(object sender, EventArgs e)
        {
            if (sender is Button b)
            {
                string itemName = b.Text;
                AddOrIncrementItem(itemName);
            }
        }

        private void AddOrIncrementItem(string itemName)
        {
            // operate on DataTable tbOrder
            if (tbOrder == null) return;
            // Use DataTable.Rows.Find (requires PrimaryKey set)
            DataRow found = null;
            try
            {
                found = tbOrder.Rows.Find(itemName);
            }
            catch
            {
                // if Find throws (e.g., primary key not set), fall back to scan
                found = null;
            }

            if (found != null)
            {
                int qty = 1;
                int.TryParse(found["Quantity"].ToString(), out qty);
                qty++;
                found["Quantity"] = qty;
            }
            else
            {
                // add new row
                var nr = tbOrder.NewRow();
                nr["FoodName"] = itemName;
                nr["Quantity"] = 1;
                tbOrder.Rows.Add(nr);
            }
        }

        private void BtnDelete_Click(object sender, EventArgs e)
        {
            // remove selected rows from bound DataTable
            if (this.dgvOrder.SelectedRows.Count > 0)
            {
                foreach (DataGridViewRow r in this.dgvOrder.SelectedRows)
                {
                    var drv = r.DataBoundItem as DataRowView;
                    if (drv != null)
                    {
                        drv.Row.Delete();
                    }
                }
            }
            else
            {
                var drv = this.dgvOrder.CurrentRow?.DataBoundItem as DataRowView;
                if (drv != null)
                {
                    drv.Row.Delete();
                }
            }
        }

        private void BtnOrder_Click(object sender, EventArgs e)
        {
            if (tbOrder == null || tbOrder.Rows.Count == 0)
            {
                MessageBox.Show("Chưa có món để order.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }

            var tableName = this.cbTable.SelectedItem != null ? this.cbTable.SelectedItem.ToString() : this.cbTable.Text;
            var sb = new StringBuilder();
            sb.AppendLine($"Order cho: {tableName}");
            sb.AppendLine(new string('-', 30));
            foreach (DataRow row in tbOrder.Rows)
            {
                if (row.RowState == DataRowState.Deleted) continue;
                var name = row["FoodName"]?.ToString() ?? "";
                var qty = row["Quantity"]?.ToString() ?? "";
                sb.AppendLine($"{name} - {qty}");
            }

            MessageBox.Show(sb.ToString(), "Order đã gửi", MessageBoxButtons.OK, MessageBoxIcon.Information);

            // clear order after sending
            tbOrder.Rows.Clear();
        }
    }
}
