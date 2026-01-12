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
    public partial class Fastfoododer : Form
    {
        private const string ColumnFoodName = "FoodName";
        private const string ColumnQuantity = "Quantity";

        private readonly Dictionary<string, DataTable> _ordersByTable = new Dictionary<string, DataTable>(StringComparer.OrdinalIgnoreCase);
        private DataTable _currentOrder;

        public Fastfoododer()
        {
            InitializeComponent();
        }

        private void Fastfoododer_Load(object sender, EventArgs e)
        {
            pictureBoxLogo.Image = SystemIcons.Information.ToBitmap();

            cbTable.Items.Clear();
            for (int i = 1; i <= 10; i++)
            {
                cbTable.Items.Add($"Bàn {i}");
            }

            if (cbTable.Items.Count > 0)
            {
                cbTable.SelectedIndex = 0;
            }

            ConfigureGrid();
        }

        private void ConfigureGrid()
        {
            dataGridViewOrder.AutoGenerateColumns = true;
            dataGridViewOrder.AutoSizeColumnsMode = DataGridViewAutoSizeColumnsMode.Fill;
            dataGridViewOrder.RowHeadersVisible = true;
            dataGridViewOrder.RowHeadersWidth = 25;
            dataGridViewOrder.SelectionMode = DataGridViewSelectionMode.FullRowSelect;
        }

        private static DataTable CreateOrderTable()
        {
            DataTable tbOrder = new DataTable();
            tbOrder.CaseSensitive = false;
            tbOrder.Columns.Add(ColumnFoodName, typeof(string));
            tbOrder.Columns.Add(ColumnQuantity, typeof(int));

            tbOrder.PrimaryKey = new[] { tbOrder.Columns[ColumnFoodName] };
            return tbOrder;
        }

        private void BindCurrentTable(string tableName)
        {
            if (string.IsNullOrWhiteSpace(tableName))
            {
                _currentOrder = null;
                dataGridViewOrder.DataSource = null;
                return;
            }

            if (!_ordersByTable.TryGetValue(tableName, out DataTable tb))
            {
                tb = CreateOrderTable();
                _ordersByTable[tableName] = tb;
            }

            _currentOrder = tb;
            dataGridViewOrder.DataSource = _currentOrder;

            if (dataGridViewOrder.Columns.Contains(ColumnFoodName))
            {
                dataGridViewOrder.Columns[ColumnFoodName].HeaderText = "Món ăn";
            }

            if (dataGridViewOrder.Columns.Contains(ColumnQuantity))
            {
                dataGridViewOrder.Columns[ColumnQuantity].HeaderText = "Số lượng";
            }
        }

        private string GetSelectedTableName()
        {
            return cbTable.SelectedItem?.ToString();
        }

        private void AddFoodToCurrentOrder(string foodName)
        {
            if (_currentOrder == null)
            {
                return;
            }

            DataRow existingRow = _currentOrder.Rows.Find(foodName);
            if (existingRow == null)
            {
                DataRow r = _currentOrder.NewRow();
                r[ColumnFoodName] = foodName;
                r[ColumnQuantity] = 1;
                _currentOrder.Rows.Add(r);
            }
            else
            {
                int currentQty = 0;
                if (existingRow[ColumnQuantity] != DBNull.Value)
                {
                    currentQty = Convert.ToInt32(existingRow[ColumnQuantity]);
                }

                existingRow[ColumnQuantity] = currentQty + 1;
            }
        }

        private void FoodButton_Click(object sender, EventArgs e)
        {
            Button btn = sender as Button;
            if (btn == null)
            {
                return;
            }

            string tableName = GetSelectedTableName();
            if (string.IsNullOrWhiteSpace(tableName))
            {
                MessageBox.Show("Vui lòng chọn tên bàn trước khi order.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }

            if (_currentOrder == null)
            {
                BindCurrentTable(tableName);
            }

            string foodName = Convert.ToString(btn.Tag);
            if (string.IsNullOrWhiteSpace(foodName))
            {
                foodName = btn.Text;
            }

            AddFoodToCurrentOrder(foodName);
        }

        private void cbTable_SelectedIndexChanged(object sender, EventArgs e)
        {
            BindCurrentTable(GetSelectedTableName());
        }

        private void btnDelete_Click(object sender, EventArgs e)
        {
            if (_currentOrder == null)
            {
                return;
            }

            if (dataGridViewOrder.CurrentRow != null && dataGridViewOrder.CurrentRow.Index >= 0)
            {
                if (dataGridViewOrder.CurrentRow.DataBoundItem is DataRowView drv)
                {
                    drv.Row.Delete();
                    return;
                }
            }

            MessageBox.Show("Vui lòng chọn một dòng để xóa.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
        }

        private void btnOrder_Click(object sender, EventArgs e)
        {
            string tableName = GetSelectedTableName();
            if (string.IsNullOrWhiteSpace(tableName) || _currentOrder == null)
            {
                return;
            }

            if (_currentOrder.Rows.Count == 0)
            {
                MessageBox.Show("Bàn hiện chưa có món nào.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }

            MessageBox.Show($"Đã gửi order cho {tableName}.", "Order", MessageBoxButtons.OK, MessageBoxIcon.Information);
            _currentOrder.Rows.Clear();
        }

        private void labelTitle_Click(object sender, EventArgs e)
        {

        }
    }
}
