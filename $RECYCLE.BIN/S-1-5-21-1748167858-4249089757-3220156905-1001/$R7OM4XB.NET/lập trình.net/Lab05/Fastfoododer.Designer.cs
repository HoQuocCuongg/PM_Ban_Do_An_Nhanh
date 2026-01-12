namespace Lab05
{
    partial class Fastfoododer
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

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
            this.pictureBoxLogo = new System.Windows.Forms.PictureBox();
            this.labelTitle = new System.Windows.Forms.Label();
            this.groupBoxMenu = new System.Windows.Forms.GroupBox();
            this.btnKhoaiTayChien = new System.Windows.Forms.Button();
            this.btnCam = new System.Windows.Forms.Button();
            this.btnCafe = new System.Windows.Forms.Button();
            this.btnLipton = new System.Windows.Forms.Button();
            this.btn7Up = new System.Windows.Forms.Button();
            this.btnCoca = new System.Windows.Forms.Button();
            this.btnPepsi = new System.Windows.Forms.Button();
            this.btnComGaTender = new System.Windows.Forms.Button();
            this.btnGaRanPhan = new System.Windows.Forms.Button();
            this.btnGaVienCola = new System.Windows.Forms.Button();
            this.btnTomVienCola = new System.Windows.Forms.Button();
            this.btnBurgerCa = new System.Windows.Forms.Button();
            this.btnBurgerTom = new System.Windows.Forms.Button();
            this.btnBurgerGa = new System.Windows.Forms.Button();
            this.btnBurgerBo = new System.Windows.Forms.Button();
            this.btnDelete = new System.Windows.Forms.Button();
            this.labelTable = new System.Windows.Forms.Label();
            this.cbTable = new System.Windows.Forms.ComboBox();
            this.btnOrder = new System.Windows.Forms.Button();
            this.panelOrderArea = new System.Windows.Forms.Panel();
            this.dataGridViewOrder = new System.Windows.Forms.DataGridView();
            ((System.ComponentModel.ISupportInitialize)(this.pictureBoxLogo)).BeginInit();
            this.groupBoxMenu.SuspendLayout();
            this.panelOrderArea.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)(this.dataGridViewOrder)).BeginInit();
            this.SuspendLayout();
            // 
            // pictureBoxLogo
            // 
            this.pictureBoxLogo.Location = new System.Drawing.Point(48, 12);
            this.pictureBoxLogo.Name = "pictureBoxLogo";
            this.pictureBoxLogo.Size = new System.Drawing.Size(72, 72);
            this.pictureBoxLogo.SizeMode = System.Windows.Forms.PictureBoxSizeMode.StretchImage;
            this.pictureBoxLogo.TabIndex = 0;
            this.pictureBoxLogo.TabStop = false;
            // 
            // labelTitle
            // 
            this.labelTitle.AutoSize = true;
            this.labelTitle.Font = new System.Drawing.Font("Microsoft Sans Serif", 18F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));
            this.labelTitle.ForeColor = System.Drawing.Color.Blue;
            this.labelTitle.Location = new System.Drawing.Point(179, 28);
            this.labelTitle.Name = "labelTitle";
            this.labelTitle.Size = new System.Drawing.Size(228, 36);
            this.labelTitle.TabIndex = 1;
            this.labelTitle.Text = "Fastfood Order";
            this.labelTitle.Click += new System.EventHandler(this.labelTitle_Click);
            // 
            // groupBoxMenu
            // 
            this.groupBoxMenu.Controls.Add(this.btnKhoaiTayChien);
            this.groupBoxMenu.Controls.Add(this.btnCam);
            this.groupBoxMenu.Controls.Add(this.btnCafe);
            this.groupBoxMenu.Controls.Add(this.btnLipton);
            this.groupBoxMenu.Controls.Add(this.btn7Up);
            this.groupBoxMenu.Controls.Add(this.btnCoca);
            this.groupBoxMenu.Controls.Add(this.btnPepsi);
            this.groupBoxMenu.Controls.Add(this.btnComGaTender);
            this.groupBoxMenu.Controls.Add(this.btnGaRanPhan);
            this.groupBoxMenu.Controls.Add(this.btnGaVienCola);
            this.groupBoxMenu.Controls.Add(this.btnTomVienCola);
            this.groupBoxMenu.Controls.Add(this.btnBurgerCa);
            this.groupBoxMenu.Controls.Add(this.btnBurgerTom);
            this.groupBoxMenu.Controls.Add(this.btnBurgerGa);
            this.groupBoxMenu.Controls.Add(this.btnBurgerBo);
            this.groupBoxMenu.Location = new System.Drawing.Point(24, 98);
            this.groupBoxMenu.Name = "groupBoxMenu";
            this.groupBoxMenu.Size = new System.Drawing.Size(516, 198);
            this.groupBoxMenu.TabIndex = 2;
            this.groupBoxMenu.TabStop = false;
            this.groupBoxMenu.Text = "Danh mục món ăn";
            // 
            // btnKhoaiTayChien
            // 
            this.btnKhoaiTayChien.ForeColor = System.Drawing.Color.Green;
            this.btnKhoaiTayChien.Location = new System.Drawing.Point(344, 138);
            this.btnKhoaiTayChien.Name = "btnKhoaiTayChien";
            this.btnKhoaiTayChien.Size = new System.Drawing.Size(152, 30);
            this.btnKhoaiTayChien.TabIndex = 14;
            this.btnKhoaiTayChien.Tag = "Khoai tây chiên";
            this.btnKhoaiTayChien.Text = "Khoai tây chiên";
            this.btnKhoaiTayChien.UseVisualStyleBackColor = true;
            this.btnKhoaiTayChien.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnCam
            // 
            this.btnCam.ForeColor = System.Drawing.Color.Red;
            this.btnCam.Location = new System.Drawing.Point(428, 102);
            this.btnCam.Name = "btnCam";
            this.btnCam.Size = new System.Drawing.Size(68, 30);
            this.btnCam.TabIndex = 13;
            this.btnCam.Tag = "Cam";
            this.btnCam.Text = "Cam";
            this.btnCam.UseVisualStyleBackColor = true;
            this.btnCam.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnCafe
            // 
            this.btnCafe.ForeColor = System.Drawing.Color.Red;
            this.btnCafe.Location = new System.Drawing.Point(344, 102);
            this.btnCafe.Name = "btnCafe";
            this.btnCafe.Size = new System.Drawing.Size(68, 30);
            this.btnCafe.TabIndex = 12;
            this.btnCafe.Tag = "Cafe";
            this.btnCafe.Text = "Cafe";
            this.btnCafe.UseVisualStyleBackColor = true;
            this.btnCafe.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnLipton
            // 
            this.btnLipton.ForeColor = System.Drawing.Color.Red;
            this.btnLipton.Location = new System.Drawing.Point(428, 66);
            this.btnLipton.Name = "btnLipton";
            this.btnLipton.Size = new System.Drawing.Size(68, 30);
            this.btnLipton.TabIndex = 11;
            this.btnLipton.Tag = "Lipton";
            this.btnLipton.Text = "Lipton";
            this.btnLipton.UseVisualStyleBackColor = true;
            this.btnLipton.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btn7Up
            // 
            this.btn7Up.ForeColor = System.Drawing.Color.Red;
            this.btn7Up.Location = new System.Drawing.Point(344, 66);
            this.btn7Up.Name = "btn7Up";
            this.btn7Up.Size = new System.Drawing.Size(68, 30);
            this.btn7Up.TabIndex = 10;
            this.btn7Up.Tag = "7 up";
            this.btn7Up.Text = "7 up";
            this.btn7Up.UseVisualStyleBackColor = true;
            this.btn7Up.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnCoca
            // 
            this.btnCoca.ForeColor = System.Drawing.Color.Red;
            this.btnCoca.Location = new System.Drawing.Point(428, 30);
            this.btnCoca.Name = "btnCoca";
            this.btnCoca.Size = new System.Drawing.Size(68, 30);
            this.btnCoca.TabIndex = 9;
            this.btnCoca.Tag = "Coca";
            this.btnCoca.Text = "Coca";
            this.btnCoca.UseVisualStyleBackColor = true;
            this.btnCoca.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnPepsi
            // 
            this.btnPepsi.ForeColor = System.Drawing.Color.Red;
            this.btnPepsi.Location = new System.Drawing.Point(344, 30);
            this.btnPepsi.Name = "btnPepsi";
            this.btnPepsi.Size = new System.Drawing.Size(68, 30);
            this.btnPepsi.TabIndex = 8;
            this.btnPepsi.Tag = "Pepsi";
            this.btnPepsi.Text = "Pepsi";
            this.btnPepsi.UseVisualStyleBackColor = true;
            this.btnPepsi.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnComGaTender
            // 
            this.btnComGaTender.ForeColor = System.Drawing.Color.Blue;
            this.btnComGaTender.Location = new System.Drawing.Point(182, 138);
            this.btnComGaTender.Name = "btnComGaTender";
            this.btnComGaTender.Size = new System.Drawing.Size(140, 30);
            this.btnComGaTender.TabIndex = 7;
            this.btnComGaTender.Tag = "Cơm Gà Tender";
            this.btnComGaTender.Text = "Cơm Gà Tender";
            this.btnComGaTender.UseVisualStyleBackColor = true;
            this.btnComGaTender.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnGaRanPhan
            // 
            this.btnGaRanPhan.ForeColor = System.Drawing.Color.Blue;
            this.btnGaRanPhan.Location = new System.Drawing.Point(182, 102);
            this.btnGaRanPhan.Name = "btnGaRanPhan";
            this.btnGaRanPhan.Size = new System.Drawing.Size(140, 30);
            this.btnGaRanPhan.TabIndex = 6;
            this.btnGaRanPhan.Tag = "Gà rán phần";
            this.btnGaRanPhan.Text = "Gà rán phần";
            this.btnGaRanPhan.UseVisualStyleBackColor = true;
            this.btnGaRanPhan.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnGaVienCola
            // 
            this.btnGaVienCola.ForeColor = System.Drawing.Color.Blue;
            this.btnGaVienCola.Location = new System.Drawing.Point(182, 66);
            this.btnGaVienCola.Name = "btnGaVienCola";
            this.btnGaVienCola.Size = new System.Drawing.Size(140, 30);
            this.btnGaVienCola.TabIndex = 5;
            this.btnGaVienCola.Tag = "Gà viên Cola";
            this.btnGaVienCola.Text = "Gà viên Cola";
            this.btnGaVienCola.UseVisualStyleBackColor = true;
            this.btnGaVienCola.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnTomVienCola
            // 
            this.btnTomVienCola.ForeColor = System.Drawing.Color.Blue;
            this.btnTomVienCola.Location = new System.Drawing.Point(182, 30);
            this.btnTomVienCola.Name = "btnTomVienCola";
            this.btnTomVienCola.Size = new System.Drawing.Size(140, 30);
            this.btnTomVienCola.TabIndex = 4;
            this.btnTomVienCola.Tag = "Tôm viên Cola";
            this.btnTomVienCola.Text = "Tôm viên Cola";
            this.btnTomVienCola.UseVisualStyleBackColor = true;
            this.btnTomVienCola.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnBurgerCa
            // 
            this.btnBurgerCa.ForeColor = System.Drawing.Color.Red;
            this.btnBurgerCa.Location = new System.Drawing.Point(20, 138);
            this.btnBurgerCa.Name = "btnBurgerCa";
            this.btnBurgerCa.Size = new System.Drawing.Size(152, 30);
            this.btnBurgerCa.TabIndex = 3;
            this.btnBurgerCa.Tag = "Burger Phô mai Cá";
            this.btnBurgerCa.Text = "Burger Phô mai Cá";
            this.btnBurgerCa.UseVisualStyleBackColor = true;
            this.btnBurgerCa.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnBurgerTom
            // 
            this.btnBurgerTom.ForeColor = System.Drawing.Color.Red;
            this.btnBurgerTom.Location = new System.Drawing.Point(20, 102);
            this.btnBurgerTom.Name = "btnBurgerTom";
            this.btnBurgerTom.Size = new System.Drawing.Size(152, 30);
            this.btnBurgerTom.TabIndex = 2;
            this.btnBurgerTom.Tag = "Burger Phô mai Tôm";
            this.btnBurgerTom.Text = "Burger Phô mai Tôm";
            this.btnBurgerTom.UseVisualStyleBackColor = true;
            this.btnBurgerTom.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnBurgerGa
            // 
            this.btnBurgerGa.ForeColor = System.Drawing.Color.Red;
            this.btnBurgerGa.Location = new System.Drawing.Point(20, 66);
            this.btnBurgerGa.Name = "btnBurgerGa";
            this.btnBurgerGa.Size = new System.Drawing.Size(152, 30);
            this.btnBurgerGa.TabIndex = 1;
            this.btnBurgerGa.Tag = "Burger Phô mai Gà";
            this.btnBurgerGa.Text = "Burger Phô mai Gà";
            this.btnBurgerGa.UseVisualStyleBackColor = true;
            this.btnBurgerGa.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnBurgerBo
            // 
            this.btnBurgerBo.ForeColor = System.Drawing.Color.Red;
            this.btnBurgerBo.Location = new System.Drawing.Point(20, 30);
            this.btnBurgerBo.Name = "btnBurgerBo";
            this.btnBurgerBo.Size = new System.Drawing.Size(152, 30);
            this.btnBurgerBo.TabIndex = 0;
            this.btnBurgerBo.Tag = "Burger Phô mai Bò";
            this.btnBurgerBo.Text = "Burger Phô mai Bò";
            this.btnBurgerBo.UseVisualStyleBackColor = true;
            this.btnBurgerBo.Click += new System.EventHandler(this.FoodButton_Click);
            // 
            // btnDelete
            // 
            this.btnDelete.Location = new System.Drawing.Point(24, 310);
            this.btnDelete.Name = "btnDelete";
            this.btnDelete.Size = new System.Drawing.Size(96, 32);
            this.btnDelete.TabIndex = 3;
            this.btnDelete.Text = "Xóa";
            this.btnDelete.UseVisualStyleBackColor = true;
            this.btnDelete.Click += new System.EventHandler(this.btnDelete_Click);
            // 
            // labelTable
            // 
            this.labelTable.AutoSize = true;
            this.labelTable.Location = new System.Drawing.Point(170, 318);
            this.labelTable.Name = "labelTable";
            this.labelTable.Size = new System.Drawing.Size(57, 16);
            this.labelTable.TabIndex = 4;
            this.labelTable.Text = "Tên bàn";
            // 
            // cbTable
            // 
            this.cbTable.DropDownStyle = System.Windows.Forms.ComboBoxStyle.DropDownList;
            this.cbTable.FormattingEnabled = true;
            this.cbTable.Location = new System.Drawing.Point(238, 314);
            this.cbTable.Name = "cbTable";
            this.cbTable.Size = new System.Drawing.Size(188, 24);
            this.cbTable.TabIndex = 5;
            this.cbTable.SelectedIndexChanged += new System.EventHandler(this.cbTable_SelectedIndexChanged);
            // 
            // btnOrder
            // 
            this.btnOrder.Location = new System.Drawing.Point(444, 310);
            this.btnOrder.Name = "btnOrder";
            this.btnOrder.Size = new System.Drawing.Size(96, 32);
            this.btnOrder.TabIndex = 6;
            this.btnOrder.Text = "Order";
            this.btnOrder.UseVisualStyleBackColor = true;
            this.btnOrder.Click += new System.EventHandler(this.btnOrder_Click);
            // 
            // panelOrderArea
            // 
            this.panelOrderArea.BackColor = System.Drawing.SystemColors.ControlDark;
            this.panelOrderArea.Controls.Add(this.dataGridViewOrder);
            this.panelOrderArea.Location = new System.Drawing.Point(24, 354);
            this.panelOrderArea.Name = "panelOrderArea";
            this.panelOrderArea.Size = new System.Drawing.Size(516, 192);
            this.panelOrderArea.TabIndex = 7;
            // 
            // dataGridViewOrder
            // 
            this.dataGridViewOrder.AllowUserToAddRows = false;
            this.dataGridViewOrder.AllowUserToDeleteRows = false;
            this.dataGridViewOrder.BackgroundColor = System.Drawing.SystemColors.Window;
            this.dataGridViewOrder.ColumnHeadersHeightSizeMode = System.Windows.Forms.DataGridViewColumnHeadersHeightSizeMode.AutoSize;
            this.dataGridViewOrder.Location = new System.Drawing.Point(8, 8);
            this.dataGridViewOrder.MultiSelect = false;
            this.dataGridViewOrder.Name = "dataGridViewOrder";
            this.dataGridViewOrder.ReadOnly = true;
            this.dataGridViewOrder.RowHeadersWidth = 51;
            this.dataGridViewOrder.RowTemplate.Height = 24;
            this.dataGridViewOrder.SelectionMode = System.Windows.Forms.DataGridViewSelectionMode.FullRowSelect;
            this.dataGridViewOrder.Size = new System.Drawing.Size(360, 176);
            this.dataGridViewOrder.TabIndex = 0;
            // 
            // Fastfoododer
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(8F, 16F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(564, 566);
            this.Controls.Add(this.panelOrderArea);
            this.Controls.Add(this.btnOrder);
            this.Controls.Add(this.cbTable);
            this.Controls.Add(this.labelTable);
            this.Controls.Add(this.btnDelete);
            this.Controls.Add(this.groupBoxMenu);
            this.Controls.Add(this.labelTitle);
            this.Controls.Add(this.pictureBoxLogo);
            this.FormBorderStyle = System.Windows.Forms.FormBorderStyle.FixedSingle;
            this.MaximizeBox = false;
            this.Name = "Fastfoododer";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterScreen;
            this.Text = "E-Order Application";
            this.Load += new System.EventHandler(this.Fastfoododer_Load);
            ((System.ComponentModel.ISupportInitialize)(this.pictureBoxLogo)).EndInit();
            this.groupBoxMenu.ResumeLayout(false);
            this.panelOrderArea.ResumeLayout(false);
            ((System.ComponentModel.ISupportInitialize)(this.dataGridViewOrder)).EndInit();
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion

        private System.Windows.Forms.PictureBox pictureBoxLogo;
        private System.Windows.Forms.Label labelTitle;
        private System.Windows.Forms.GroupBox groupBoxMenu;
        private System.Windows.Forms.Button btnBurgerBo;
        private System.Windows.Forms.Button btnBurgerGa;
        private System.Windows.Forms.Button btnBurgerTom;
        private System.Windows.Forms.Button btnBurgerCa;
        private System.Windows.Forms.Button btnTomVienCola;
        private System.Windows.Forms.Button btnGaVienCola;
        private System.Windows.Forms.Button btnGaRanPhan;
        private System.Windows.Forms.Button btnComGaTender;
        private System.Windows.Forms.Button btnPepsi;
        private System.Windows.Forms.Button btnCoca;
        private System.Windows.Forms.Button btn7Up;
        private System.Windows.Forms.Button btnLipton;
        private System.Windows.Forms.Button btnCafe;
        private System.Windows.Forms.Button btnCam;
        private System.Windows.Forms.Button btnKhoaiTayChien;
        private System.Windows.Forms.Button btnDelete;
        private System.Windows.Forms.Label labelTable;
        private System.Windows.Forms.ComboBox cbTable;
        private System.Windows.Forms.Button btnOrder;
        private System.Windows.Forms.Panel panelOrderArea;
        private System.Windows.Forms.DataGridView dataGridViewOrder;
    }
}

