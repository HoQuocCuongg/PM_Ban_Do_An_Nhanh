namespace Lab04
{
    partial class DentalPaymentApp
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Label lblName;
        private System.Windows.Forms.TextBox txtName;
        private System.Windows.Forms.CheckBox chkClean;
        private System.Windows.Forms.Label lblCleanCost;
        private System.Windows.Forms.CheckBox chkWhitening;
        private System.Windows.Forms.Label lblWhiteningCost;
        private System.Windows.Forms.CheckBox chkXRay;
        private System.Windows.Forms.Label lblXRayCost;
        private System.Windows.Forms.Label lblFilling;
        private System.Windows.Forms.NumericUpDown numFilling;
        private System.Windows.Forms.Label lblFillCost;
        private System.Windows.Forms.Label lblTotal;
        private System.Windows.Forms.TextBox txtTotal;
        private System.Windows.Forms.Button btnExit;
        private System.Windows.Forms.Button btnCalc;
        private System.Windows.Forms.ListBox lstPayments;
        private System.Windows.Forms.Button btnSave;
        private System.Windows.Forms.Button btnLoad;
        private System.Windows.Forms.Button btnOptions;
        private System.Windows.Forms.GroupBox grpPrices;
        private System.Windows.Forms.Label lblPriceClean;
        private System.Windows.Forms.Label lblPriceWhitening;
        private System.Windows.Forms.Label lblPriceXRay;
        private System.Windows.Forms.Label lblPriceFillingUnit;
        private System.Windows.Forms.NumericUpDown numPriceClean;
        private System.Windows.Forms.NumericUpDown numPriceWhitening;
        private System.Windows.Forms.NumericUpDown numPriceXRay;
        private System.Windows.Forms.NumericUpDown numPriceFillingUnit;
        private System.Windows.Forms.Button btnPricesSave;
        private System.Windows.Forms.Button btnPricesCancel;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblName = new System.Windows.Forms.Label();
            this.txtName = new System.Windows.Forms.TextBox();
            this.chkClean = new System.Windows.Forms.CheckBox();
            this.lblCleanCost = new System.Windows.Forms.Label();
            this.chkWhitening = new System.Windows.Forms.CheckBox();
            this.lblWhiteningCost = new System.Windows.Forms.Label();
            this.chkXRay = new System.Windows.Forms.CheckBox();
            this.lblXRayCost = new System.Windows.Forms.Label();
            this.lblFilling = new System.Windows.Forms.Label();
            this.numFilling = new System.Windows.Forms.NumericUpDown();
            this.lblFillCost = new System.Windows.Forms.Label();
            this.lblTotal = new System.Windows.Forms.Label();
            this.txtTotal = new System.Windows.Forms.TextBox();
            this.btnExit = new System.Windows.Forms.Button();
            this.btnCalc = new System.Windows.Forms.Button();
            this.lstPayments = new System.Windows.Forms.ListBox();
            this.btnSave = new System.Windows.Forms.Button();
            this.btnLoad = new System.Windows.Forms.Button();
            this.btnOptions = new System.Windows.Forms.Button();
            this.grpPrices = new System.Windows.Forms.GroupBox();
            this.lblPriceClean = new System.Windows.Forms.Label();
            this.lblPriceWhitening = new System.Windows.Forms.Label();
            this.lblPriceXRay = new System.Windows.Forms.Label();
            this.lblPriceFillingUnit = new System.Windows.Forms.Label();
            this.numPriceClean = new System.Windows.Forms.NumericUpDown();
            this.numPriceWhitening = new System.Windows.Forms.NumericUpDown();
            this.numPriceXRay = new System.Windows.Forms.NumericUpDown();
            this.numPriceFillingUnit = new System.Windows.Forms.NumericUpDown();
            this.btnPricesSave = new System.Windows.Forms.Button();
            this.btnPricesCancel = new System.Windows.Forms.Button();
            ((System.ComponentModel.ISupportInitialize)(this.numFilling)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numPriceClean)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numPriceWhitening)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numPriceXRay)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numPriceFillingUnit)).BeginInit();
            this.SuspendLayout();
            // 
            // lblTitle
            // 
            this.lblTitle.Font = new System.Drawing.Font("Impact", 17F);
            this.lblTitle.ForeColor = System.Drawing.Color.Blue;
            this.lblTitle.Location = new System.Drawing.Point(12, 9);
            this.lblTitle.Name = "lblTitle";
            this.lblTitle.Size = new System.Drawing.Size(869, 40);
            this.lblTitle.TabIndex = 0;
            this.lblTitle.Text = "Dental Payment Form";
            this.lblTitle.TextAlign = System.Drawing.ContentAlignment.MiddleCenter;
            // 
            // lblName
            // 
            this.lblName.AutoSize = true;
            this.lblName.Location = new System.Drawing.Point(85, 72);
            this.lblName.Name = "lblName";
            this.lblName.Size = new System.Drawing.Size(103, 16);
            this.lblName.TabIndex = 1;
            this.lblName.Text = "Tên khách hàng";
            // 
            // txtName
            // 
            this.txtName.ForeColor = System.Drawing.Color.Red;
            this.txtName.Location = new System.Drawing.Point(208, 69);
            this.txtName.Name = "txtName";
            this.txtName.Size = new System.Drawing.Size(255, 22);
            this.txtName.TabIndex = 2;
            // 
            // chkClean
            // 
            this.chkClean.AutoSize = true;
            this.chkClean.Location = new System.Drawing.Point(88, 112);
            this.chkClean.Name = "chkClean";
            this.chkClean.Size = new System.Drawing.Size(75, 20);
            this.chkClean.TabIndex = 3;
            this.chkClean.Text = "Cạo vôi";
            this.chkClean.UseVisualStyleBackColor = true;
            // 
            // lblCleanCost
            // 
            this.lblCleanCost.AutoSize = true;
            this.lblCleanCost.Location = new System.Drawing.Point(386, 113);
            this.lblCleanCost.Name = "lblCleanCost";
            this.lblCleanCost.Size = new System.Drawing.Size(59, 16);
            this.lblCleanCost.TabIndex = 4;
            this.lblCleanCost.Text = "$100.000";
            // 
            // chkWhitening
            // 
            this.chkWhitening.AutoSize = true;
            this.chkWhitening.Location = new System.Drawing.Point(88, 148);
            this.chkWhitening.Name = "chkWhitening";
            this.chkWhitening.Size = new System.Drawing.Size(86, 20);
            this.chkWhitening.TabIndex = 5;
            this.chkWhitening.Text = "Tẩy trắng";
            this.chkWhitening.UseVisualStyleBackColor = true;
            // 
            // lblWhiteningCost
            // 
            this.lblWhiteningCost.AutoSize = true;
            this.lblWhiteningCost.Location = new System.Drawing.Point(376, 149);
            this.lblWhiteningCost.Name = "lblWhiteningCost";
            this.lblWhiteningCost.Size = new System.Drawing.Size(69, 16);
            this.lblWhiteningCost.TabIndex = 6;
            this.lblWhiteningCost.Text = "$1.200.000";
            this.lblWhiteningCost.Click += new System.EventHandler(this.lblWhiteningCost_Click);
            // 
            // chkXRay
            // 
            this.chkXRay.AutoSize = true;
            this.chkXRay.Location = new System.Drawing.Point(88, 184);
            this.chkXRay.Name = "chkXRay";
            this.chkXRay.Size = new System.Drawing.Size(117, 20);
            this.chkXRay.TabIndex = 7;
            this.chkXRay.Text = "Chụp hình răng";
            this.chkXRay.UseVisualStyleBackColor = true;
            // 
            // lblXRayCost
            // 
            this.lblXRayCost.AutoSize = true;
            this.lblXRayCost.Location = new System.Drawing.Point(386, 185);
            this.lblXRayCost.Name = "lblXRayCost";
            this.lblXRayCost.Size = new System.Drawing.Size(59, 16);
            this.lblXRayCost.TabIndex = 8;
            this.lblXRayCost.Text = "$200.000";
            this.lblXRayCost.Click += new System.EventHandler(this.lblXRayCost_Click);
            // 
            // lblFilling
            // 
            this.lblFilling.AutoSize = true;
            this.lblFilling.Location = new System.Drawing.Point(85, 228);
            this.lblFilling.Name = "lblFilling";
            this.lblFilling.Size = new System.Drawing.Size(69, 16);
            this.lblFilling.TabIndex = 9;
            this.lblFilling.Text = "Trám răng";
            // 
            // numFilling
            // 
            this.numFilling.Location = new System.Drawing.Point(170, 222);
            this.numFilling.Maximum = new decimal(new int[] {
            32,
            0,
            0,
            0});
            this.numFilling.Name = "numFilling";
            this.numFilling.Size = new System.Drawing.Size(60, 22);
            this.numFilling.TabIndex = 10;
            // 
            // lblFillCost
            // 
            this.lblFillCost.AutoSize = true;
            this.lblFillCost.Location = new System.Drawing.Point(371, 228);
            this.lblFillCost.Name = "lblFillCost";
            this.lblFillCost.Size = new System.Drawing.Size(74, 16);
            this.lblFillCost.TabIndex = 11;
            this.lblFillCost.Text = "$80.000/cái";
            // 
            // lblTotal
            // 
            this.lblTotal.AutoSize = true;
            this.lblTotal.Location = new System.Drawing.Point(205, 278);
            this.lblTotal.Name = "lblTotal";
            this.lblTotal.Size = new System.Drawing.Size(38, 16);
            this.lblTotal.TabIndex = 12;
            this.lblTotal.Text = "Total";
            // 
            // txtTotal
            // 
            this.txtTotal.BackColor = System.Drawing.SystemColors.Window;
            this.txtTotal.Location = new System.Drawing.Point(251, 275);
            this.txtTotal.Name = "txtTotal";
            this.txtTotal.ReadOnly = true;
            this.txtTotal.Size = new System.Drawing.Size(194, 22);
            this.txtTotal.TabIndex = 13;
            this.txtTotal.TabStop = false;
            // 
            // btnExit
            // 
            this.btnExit.Location = new System.Drawing.Point(105, 330);
            this.btnExit.Name = "btnExit";
            this.btnExit.Size = new System.Drawing.Size(100, 32);
            this.btnExit.TabIndex = 14;
            this.btnExit.Text = "Thoát";
            this.btnExit.UseVisualStyleBackColor = true;
            this.btnExit.Click += new System.EventHandler(this.btnExit_Click);
            // 
            // btnCalc
            // 
            this.btnCalc.Location = new System.Drawing.Point(345, 330);
            this.btnCalc.Name = "btnCalc";
            this.btnCalc.Size = new System.Drawing.Size(100, 32);
            this.btnCalc.TabIndex = 15;
            this.btnCalc.Text = "Tính tiền";
            this.btnCalc.UseVisualStyleBackColor = true;
            this.btnCalc.Click += new System.EventHandler(this.btnCalc_Click);
            // 
            // lstPayments
            // 
            this.lstPayments.FormattingEnabled = true;
            this.lstPayments.ItemHeight = 16;
            this.lstPayments.Location = new System.Drawing.Point(496, 69);
            this.lstPayments.Name = "lstPayments";
            this.lstPayments.Size = new System.Drawing.Size(372, 228);
            this.lstPayments.TabIndex = 16;
            // 
            // btnSave
            // 
            this.btnSave.Location = new System.Drawing.Point(496, 330);
            this.btnSave.Name = "btnSave";
            this.btnSave.Size = new System.Drawing.Size(100, 32);
            this.btnSave.TabIndex = 17;
            this.btnSave.Text = "Lưu";
            this.btnSave.UseVisualStyleBackColor = true;
            this.btnSave.Click += new System.EventHandler(this.btnSave_Click);
            // 
            // btnLoad
            // 
            this.btnLoad.Location = new System.Drawing.Point(632, 330);
            this.btnLoad.Name = "btnLoad";
            this.btnLoad.Size = new System.Drawing.Size(100, 32);
            this.btnLoad.TabIndex = 18;
            this.btnLoad.Text = "Đọc file";
            this.btnLoad.UseVisualStyleBackColor = true;
            this.btnLoad.Click += new System.EventHandler(this.btnLoad_Click);
            // 
            // btnOptions
            // 
            this.btnOptions.Location = new System.Drawing.Point(768, 330);
            this.btnOptions.Name = "btnOptions";
            this.btnOptions.Size = new System.Drawing.Size(100, 32);
            this.btnOptions.TabIndex = 19;
            this.btnOptions.Text = "Tùy chọn";
            this.btnOptions.UseVisualStyleBackColor = true;
            this.btnOptions.Click += new System.EventHandler(this.btnOptions_Click);

            // 
            // grpPrices
            // 
            this.grpPrices.Controls.Add(this.btnPricesCancel);
            this.grpPrices.Controls.Add(this.btnPricesSave);
            this.grpPrices.Controls.Add(this.numPriceFillingUnit);
            this.grpPrices.Controls.Add(this.numPriceXRay);
            this.grpPrices.Controls.Add(this.numPriceWhitening);
            this.grpPrices.Controls.Add(this.numPriceClean);
            this.grpPrices.Controls.Add(this.lblPriceFillingUnit);
            this.grpPrices.Controls.Add(this.lblPriceXRay);
            this.grpPrices.Controls.Add(this.lblPriceWhitening);
            this.grpPrices.Controls.Add(this.lblPriceClean);
            this.grpPrices.Location = new System.Drawing.Point(496, 69);
            this.grpPrices.Name = "grpPrices";
            this.grpPrices.Size = new System.Drawing.Size(372, 228);
            this.grpPrices.TabIndex = 20;
            this.grpPrices.TabStop = false;
            this.grpPrices.Text = "Đơn giá";
            this.grpPrices.Visible = false;

            // 
            // lblPriceClean
            // 
            this.lblPriceClean.AutoSize = true;
            this.lblPriceClean.Location = new System.Drawing.Point(12, 30);
            this.lblPriceClean.Name = "lblPriceClean";
            this.lblPriceClean.Size = new System.Drawing.Size(52, 16);
            this.lblPriceClean.TabIndex = 0;
            this.lblPriceClean.Text = "Cạo vôi";

            // 
            // lblPriceWhitening
            // 
            this.lblPriceWhitening.AutoSize = true;
            this.lblPriceWhitening.Location = new System.Drawing.Point(12, 66);
            this.lblPriceWhitening.Name = "lblPriceWhitening";
            this.lblPriceWhitening.Size = new System.Drawing.Size(58, 16);
            this.lblPriceWhitening.TabIndex = 1;
            this.lblPriceWhitening.Text = "Tẩy trắng";

            // 
            // lblPriceXRay
            // 
            this.lblPriceXRay.AutoSize = true;
            this.lblPriceXRay.Location = new System.Drawing.Point(12, 102);
            this.lblPriceXRay.Name = "lblPriceXRay";
            this.lblPriceXRay.Size = new System.Drawing.Size(93, 16);
            this.lblPriceXRay.TabIndex = 2;
            this.lblPriceXRay.Text = "Chụp hình răng";

            // 
            // lblPriceFillingUnit
            // 
            this.lblPriceFillingUnit.AutoSize = true;
            this.lblPriceFillingUnit.Location = new System.Drawing.Point(12, 138);
            this.lblPriceFillingUnit.Name = "lblPriceFillingUnit";
            this.lblPriceFillingUnit.Size = new System.Drawing.Size(111, 16);
            this.lblPriceFillingUnit.TabIndex = 3;
            this.lblPriceFillingUnit.Text = "Trám răng (mỗi cái)";

            // 
            // numPriceClean
            // 
            this.numPriceClean.Increment = new decimal(new int[] {
            1000,
            0,
            0,
            0});
            this.numPriceClean.Location = new System.Drawing.Point(190, 28);
            this.numPriceClean.Maximum = new decimal(new int[] {
            1000000000,
            0,
            0,
            0});
            this.numPriceClean.Name = "numPriceClean";
            this.numPriceClean.Size = new System.Drawing.Size(160, 22);
            this.numPriceClean.TabIndex = 4;
            this.numPriceClean.ThousandsSeparator = true;

            // 
            // numPriceWhitening
            // 
            this.numPriceWhitening.Increment = new decimal(new int[] {
            1000,
            0,
            0,
            0});
            this.numPriceWhitening.Location = new System.Drawing.Point(190, 64);
            this.numPriceWhitening.Maximum = new decimal(new int[] {
            1000000000,
            0,
            0,
            0});
            this.numPriceWhitening.Name = "numPriceWhitening";
            this.numPriceWhitening.Size = new System.Drawing.Size(160, 22);
            this.numPriceWhitening.TabIndex = 5;
            this.numPriceWhitening.ThousandsSeparator = true;

            // 
            // numPriceXRay
            // 
            this.numPriceXRay.Increment = new decimal(new int[] {
            1000,
            0,
            0,
            0});
            this.numPriceXRay.Location = new System.Drawing.Point(190, 100);
            this.numPriceXRay.Maximum = new decimal(new int[] {
            1000000000,
            0,
            0,
            0});
            this.numPriceXRay.Name = "numPriceXRay";
            this.numPriceXRay.Size = new System.Drawing.Size(160, 22);
            this.numPriceXRay.TabIndex = 6;
            this.numPriceXRay.ThousandsSeparator = true;

            // 
            // numPriceFillingUnit
            // 
            this.numPriceFillingUnit.Increment = new decimal(new int[] {
            1000,
            0,
            0,
            0});
            this.numPriceFillingUnit.Location = new System.Drawing.Point(190, 136);
            this.numPriceFillingUnit.Maximum = new decimal(new int[] {
            1000000000,
            0,
            0,
            0});
            this.numPriceFillingUnit.Name = "numPriceFillingUnit";
            this.numPriceFillingUnit.Size = new System.Drawing.Size(160, 22);
            this.numPriceFillingUnit.TabIndex = 7;
            this.numPriceFillingUnit.ThousandsSeparator = true;

            // 
            // btnPricesSave
            // 
            this.btnPricesSave.Location = new System.Drawing.Point(190, 182);
            this.btnPricesSave.Name = "btnPricesSave";
            this.btnPricesSave.Size = new System.Drawing.Size(75, 30);
            this.btnPricesSave.TabIndex = 8;
            this.btnPricesSave.Text = "Lưu";
            this.btnPricesSave.UseVisualStyleBackColor = true;
            this.btnPricesSave.Click += new System.EventHandler(this.btnPricesSave_Click);

            // 
            // btnPricesCancel
            // 
            this.btnPricesCancel.Location = new System.Drawing.Point(275, 182);
            this.btnPricesCancel.Name = "btnPricesCancel";
            this.btnPricesCancel.Size = new System.Drawing.Size(75, 30);
            this.btnPricesCancel.TabIndex = 9;
            this.btnPricesCancel.Text = "Hủy";
            this.btnPricesCancel.UseVisualStyleBackColor = true;
            this.btnPricesCancel.Click += new System.EventHandler(this.btnPricesCancel_Click);
            // 
            // DentalPaymentApp
            // 
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.None;
            this.ClientSize = new System.Drawing.Size(893, 401);
            this.Controls.Add(this.btnOptions);
            this.Controls.Add(this.btnLoad);
            this.Controls.Add(this.btnSave);
            this.Controls.Add(this.grpPrices);
            this.Controls.Add(this.lstPayments);
            this.Controls.Add(this.btnCalc);
            this.Controls.Add(this.btnExit);
            this.Controls.Add(this.txtTotal);
            this.Controls.Add(this.lblTotal);
            this.Controls.Add(this.lblFillCost);
            this.Controls.Add(this.numFilling);
            this.Controls.Add(this.lblFilling);
            this.Controls.Add(this.lblXRayCost);
            this.Controls.Add(this.chkXRay);
            this.Controls.Add(this.lblWhiteningCost);
            this.Controls.Add(this.chkWhitening);
            this.Controls.Add(this.lblCleanCost);
            this.Controls.Add(this.chkClean);
            this.Controls.Add(this.txtName);
            this.Controls.Add(this.lblName);
            this.Controls.Add(this.lblTitle);
            this.Name = "DentalPaymentApp";
            this.Text = "Dental Payment Application";
            this.Load += new System.EventHandler(this.DentalPaymentApp_Load);
            ((System.ComponentModel.ISupportInitialize)(this.numFilling)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numPriceClean)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numPriceWhitening)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numPriceXRay)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numPriceFillingUnit)).EndInit();
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion
    }
}

