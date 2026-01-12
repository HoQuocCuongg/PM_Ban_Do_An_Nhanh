using System;
using System.Windows.Forms;

namespace Lab04
{
    internal sealed class PriceOptionsForm : Form
    {
        private readonly string _pricesFilePath;

        private TableLayoutPanel table;
        private Label lblClean;
        private Label lblWhitening;
        private Label lblXRay;
        private Label lblFillingUnit;
        private NumericUpDown numClean;
        private NumericUpDown numWhitening;
        private NumericUpDown numXRay;
        private NumericUpDown numFillingUnit;
        private FlowLayoutPanel buttonPanel;
        private Button btnOk;
        private Button btnCancel;

        public PriceOptionsForm(string pricesFilePath)
        {
            _pricesFilePath = pricesFilePath;
            InitializeComponent();
            Load += PriceOptionsForm_Load;
        }

        private void PriceOptionsForm_Load(object sender, EventArgs e)
        {
            var prices = ServicePrices.Load(_pricesFilePath);
            numClean.Value = prices.Clean;
            numWhitening.Value = prices.Whitening;
            numXRay.Value = prices.XRay;
            numFillingUnit.Value = prices.FillingUnit;
        }

        private void InitializeComponent()
        {
            this.table = new TableLayoutPanel();
            this.lblClean = new Label();
            this.lblWhitening = new Label();
            this.lblXRay = new Label();
            this.lblFillingUnit = new Label();
            this.numClean = new NumericUpDown();
            this.numWhitening = new NumericUpDown();
            this.numXRay = new NumericUpDown();
            this.numFillingUnit = new NumericUpDown();
            this.buttonPanel = new FlowLayoutPanel();
            this.btnOk = new Button();
            this.btnCancel = new Button();

            ((System.ComponentModel.ISupportInitialize)(this.numClean)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numWhitening)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numXRay)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numFillingUnit)).BeginInit();

            // 
            // PriceOptionsForm
            // 
            this.Text = "Tùy chọn đơn giá";
            this.StartPosition = FormStartPosition.CenterParent;
            this.FormBorderStyle = FormBorderStyle.FixedDialog;
            this.MaximizeBox = false;
            this.MinimizeBox = false;
            this.ClientSize = new System.Drawing.Size(420, 250);

            // 
            // table
            // 
            this.table.ColumnCount = 2;
            this.table.RowCount = 6;
            this.table.Dock = DockStyle.Fill;
            this.table.Padding = new Padding(12);
            this.table.ColumnStyles.Add(new ColumnStyle(SizeType.Percent, 55F));
            this.table.ColumnStyles.Add(new ColumnStyle(SizeType.Percent, 45F));
            this.table.RowStyles.Add(new RowStyle(SizeType.Absolute, 32F));
            this.table.RowStyles.Add(new RowStyle(SizeType.Absolute, 32F));
            this.table.RowStyles.Add(new RowStyle(SizeType.Absolute, 32F));
            this.table.RowStyles.Add(new RowStyle(SizeType.Absolute, 32F));
            this.table.RowStyles.Add(new RowStyle(SizeType.Percent, 100F));
            this.table.RowStyles.Add(new RowStyle(SizeType.Absolute, 40F));

            // 
            // labels
            // 
            this.lblClean.AutoSize = true;
            this.lblClean.Text = "Cạo vôi";
            this.lblClean.Anchor = AnchorStyles.Left;

            this.lblWhitening.AutoSize = true;
            this.lblWhitening.Text = "Tẩy trắng";
            this.lblWhitening.Anchor = AnchorStyles.Left;

            this.lblXRay.AutoSize = true;
            this.lblXRay.Text = "Chụp hình răng";
            this.lblXRay.Anchor = AnchorStyles.Left;

            this.lblFillingUnit.AutoSize = true;
            this.lblFillingUnit.Text = "Trám răng (mỗi cái)";
            this.lblFillingUnit.Anchor = AnchorStyles.Left;

            // 
            // numeric
            // 
            SetupMoneyNumeric(this.numClean);
            SetupMoneyNumeric(this.numWhitening);
            SetupMoneyNumeric(this.numXRay);
            SetupMoneyNumeric(this.numFillingUnit);

            // 
            // buttonPanel
            // 
            this.buttonPanel.FlowDirection = FlowDirection.RightToLeft;
            this.buttonPanel.Dock = DockStyle.Fill;

            // 
            // btnOk
            // 
            this.btnOk.Text = "OK";
            this.btnOk.Width = 90;
            this.btnOk.Height = 30;
            this.btnOk.Click += btnOk_Click;

            // 
            // btnCancel
            // 
            this.btnCancel.Text = "Hủy";
            this.btnCancel.Width = 90;
            this.btnCancel.Height = 30;
            this.btnCancel.Click += (s, e) => { this.DialogResult = DialogResult.Cancel; this.Close(); };

            this.buttonPanel.Controls.Add(this.btnOk);
            this.buttonPanel.Controls.Add(this.btnCancel);

            // add to table
            this.table.Controls.Add(this.lblClean, 0, 0);
            this.table.Controls.Add(this.numClean, 1, 0);
            this.table.Controls.Add(this.lblWhitening, 0, 1);
            this.table.Controls.Add(this.numWhitening, 1, 1);
            this.table.Controls.Add(this.lblXRay, 0, 2);
            this.table.Controls.Add(this.numXRay, 1, 2);
            this.table.Controls.Add(this.lblFillingUnit, 0, 3);
            this.table.Controls.Add(this.numFillingUnit, 1, 3);
            this.table.Controls.Add(new Panel(), 0, 4);
            this.table.SetColumnSpan(this.buttonPanel, 2);
            this.table.Controls.Add(this.buttonPanel, 0, 5);

            this.Controls.Add(this.table);

            this.AcceptButton = this.btnOk;
            this.CancelButton = this.btnCancel;

            ((System.ComponentModel.ISupportInitialize)(this.numClean)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numWhitening)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numXRay)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numFillingUnit)).EndInit();
        }

        private static void SetupMoneyNumeric(NumericUpDown num)
        {
            num.DecimalPlaces = 0;
            num.Maximum = 1000000000m;
            num.Minimum = 0m;
            num.Increment = 1000m;
            num.ThousandsSeparator = true;
            num.Width = 150;
            num.Anchor = AnchorStyles.Left;
        }

        private void btnOk_Click(object sender, EventArgs e)
        {
            var prices = new ServicePrices
            {
                Clean = numClean.Value,
                Whitening = numWhitening.Value,
                XRay = numXRay.Value,
                FillingUnit = numFillingUnit.Value,
            };

            prices.Save(_pricesFilePath);

            DialogResult = DialogResult.OK;
            Close();
        }
    }
}
