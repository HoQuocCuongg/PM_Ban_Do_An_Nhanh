namespace Lab04
{
    partial class frmSinhvien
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
            this.lblTitle = new System.Windows.Forms.Label();
            this.lblHoten = new System.Windows.Forms.Label();
            this.txtHoten = new System.Windows.Forms.TextBox();
            this.btCapnhat = new System.Windows.Forms.Button();
            this.grpBandau = new System.Windows.Forms.GroupBox();
            this.lstBandau = new System.Windows.Forms.ListBox();
            this.grpKetqua = new System.Windows.Forms.GroupBox();
            this.lstKetqua = new System.Windows.Forms.ListBox();
            this.btTraisangphai = new System.Windows.Forms.Button();
            this.btPhaisangtrai = new System.Windows.Forms.Button();
            this.btTatcatraisangphai = new System.Windows.Forms.Button();
            this.btTatcaphaisangtrai = new System.Windows.Forms.Button();
            this.btXoa = new System.Windows.Forms.Button();
            this.btKetthuc = new System.Windows.Forms.Button();
            this.grpBandau.SuspendLayout();
            this.grpKetqua.SuspendLayout();
            this.SuspendLayout();
            // 
            // lblTitle
            // 
            this.lblTitle.Font = new System.Drawing.Font("Microsoft Sans Serif", 18F, System.Drawing.FontStyle.Bold);
            this.lblTitle.Location = new System.Drawing.Point(12, 9);
            this.lblTitle.Name = "lblTitle";
            this.lblTitle.Size = new System.Drawing.Size(860, 40);
            this.lblTitle.TabIndex = 0;
            this.lblTitle.Text = "DANH SÁCH SINH VIÊN";
            this.lblTitle.TextAlign = System.Drawing.ContentAlignment.MiddleCenter;
            // 
            // lblHoten
            // 
            this.lblHoten.AutoSize = true;
            this.lblHoten.Location = new System.Drawing.Point(65, 70);
            this.lblHoten.Name = "lblHoten";
            this.lblHoten.Size = new System.Drawing.Size(67, 16);
            this.lblHoten.TabIndex = 1;
            this.lblHoten.Text = "Họ và tên:";
            // 
            // txtHoten
            // 
            this.txtHoten.Location = new System.Drawing.Point(150, 67);
            this.txtHoten.Name = "txtHoten";
            this.txtHoten.Size = new System.Drawing.Size(372, 22);
            this.txtHoten.TabIndex = 2;
            // 
            // btCapnhat
            // 
            this.btCapnhat.Location = new System.Drawing.Point(552, 64);
            this.btCapnhat.Name = "btCapnhat";
            this.btCapnhat.Size = new System.Drawing.Size(92, 28);
            this.btCapnhat.TabIndex = 3;
            this.btCapnhat.Text = "Cập Nhật";
            this.btCapnhat.UseVisualStyleBackColor = false;
            this.btCapnhat.Click += new System.EventHandler(this.btCapnhat_Click);
            // 
            // grpBandau
            // 
            this.grpBandau.Controls.Add(this.lstBandau);
            this.grpBandau.Location = new System.Drawing.Point(68, 110);
            this.grpBandau.Name = "grpBandau";
            this.grpBandau.Size = new System.Drawing.Size(320, 310);
            this.grpBandau.TabIndex = 4;
            this.grpBandau.TabStop = false;
            this.grpBandau.Text = "Lớp A";
            // 
            // lstBandau
            // 
            this.lstBandau.FormattingEnabled = true;
            this.lstBandau.ItemHeight = 16;
            this.lstBandau.Location = new System.Drawing.Point(14, 24);
            this.lstBandau.Name = "lstBandau";
            this.lstBandau.SelectionMode = System.Windows.Forms.SelectionMode.MultiExtended;
            this.lstBandau.Size = new System.Drawing.Size(292, 276);
            this.lstBandau.TabIndex = 0;
            this.lstBandau.SelectedIndexChanged += new System.EventHandler(this.lstBandau_SelectedIndexChanged);
            // 
            // grpKetqua
            // 
            this.grpKetqua.Controls.Add(this.lstKetqua);
            this.grpKetqua.Location = new System.Drawing.Point(552, 110);
            this.grpKetqua.Name = "grpKetqua";
            this.grpKetqua.Size = new System.Drawing.Size(320, 310);
            this.grpKetqua.TabIndex = 5;
            this.grpKetqua.TabStop = false;
            this.grpKetqua.Text = "Lớp B";
            // 
            // lstKetqua
            // 
            this.lstKetqua.FormattingEnabled = true;
            this.lstKetqua.ItemHeight = 16;
            this.lstKetqua.Location = new System.Drawing.Point(14, 24);
            this.lstKetqua.Name = "lstKetqua";
            this.lstKetqua.SelectionMode = System.Windows.Forms.SelectionMode.MultiExtended;
            this.lstKetqua.Size = new System.Drawing.Size(292, 276);
            this.lstKetqua.TabIndex = 0;
            // 
            // btTraisangphai
            // 
            this.btTraisangphai.Location = new System.Drawing.Point(420, 180);
            this.btTraisangphai.Name = "btTraisangphai";
            this.btTraisangphai.Size = new System.Drawing.Size(48, 28);
            this.btTraisangphai.TabIndex = 6;
            this.btTraisangphai.Text = ">";
            this.btTraisangphai.UseVisualStyleBackColor = false;
            this.btTraisangphai.Click += new System.EventHandler(this.btTraisangphai_Click);
            // 
            // btPhaisangtrai
            // 
            this.btPhaisangtrai.Location = new System.Drawing.Point(474, 180);
            this.btPhaisangtrai.Name = "btPhaisangtrai";
            this.btPhaisangtrai.Size = new System.Drawing.Size(48, 28);
            this.btPhaisangtrai.TabIndex = 7;
            this.btPhaisangtrai.Text = "<";
            this.btPhaisangtrai.UseVisualStyleBackColor = false;
            this.btPhaisangtrai.Click += new System.EventHandler(this.btPhaisangtrai_Click);
            // 
            // btTatcatraisangphai
            // 
            this.btTatcatraisangphai.Location = new System.Drawing.Point(420, 220);
            this.btTatcatraisangphai.Name = "btTatcatraisangphai";
            this.btTatcatraisangphai.Size = new System.Drawing.Size(48, 28);
            this.btTatcatraisangphai.TabIndex = 8;
            this.btTatcatraisangphai.Text = ">>";
            this.btTatcatraisangphai.UseVisualStyleBackColor = false;
            this.btTatcatraisangphai.Click += new System.EventHandler(this.btTatcatraisangphai_Click);
            // 
            // btTatcaphaisangtrai
            // 
            this.btTatcaphaisangtrai.Location = new System.Drawing.Point(474, 220);
            this.btTatcaphaisangtrai.Name = "btTatcaphaisangtrai";
            this.btTatcaphaisangtrai.Size = new System.Drawing.Size(48, 28);
            this.btTatcaphaisangtrai.TabIndex = 9;
            this.btTatcaphaisangtrai.Text = "<<";
            this.btTatcaphaisangtrai.UseVisualStyleBackColor = false;
            this.btTatcaphaisangtrai.Click += new System.EventHandler(this.btTatcaphaisangtrai_Click);
            // 
            // btXoa
            // 
            this.btXoa.Location = new System.Drawing.Point(180, 435);
            this.btXoa.Name = "btXoa";
            this.btXoa.Size = new System.Drawing.Size(92, 32);
            this.btXoa.TabIndex = 10;
            this.btXoa.Text = "Xóa";
            this.btXoa.UseVisualStyleBackColor = false;
            this.btXoa.Click += new System.EventHandler(this.btXoa_Click);
            // 
            // btKetthuc
            // 
            this.btKetthuc.Location = new System.Drawing.Point(650, 435);
            this.btKetthuc.Name = "btKetthuc";
            this.btKetthuc.Size = new System.Drawing.Size(92, 32);
            this.btKetthuc.TabIndex = 11;
            this.btKetthuc.Text = "Kết thúc";
            this.btKetthuc.UseVisualStyleBackColor = false;
            this.btKetthuc.Click += new System.EventHandler(this.btKettuc_Click);
            // 
            // frmSinhvien
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(8F, 16F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.BackColor = System.Drawing.Color.Cornsilk;
            this.ClientSize = new System.Drawing.Size(924, 491);
            this.Controls.Add(this.btKetthuc);
            this.Controls.Add(this.btXoa);
            this.Controls.Add(this.btTatcaphaisangtrai);
            this.Controls.Add(this.btTatcatraisangphai);
            this.Controls.Add(this.btPhaisangtrai);
            this.Controls.Add(this.btTraisangphai);
            this.Controls.Add(this.grpKetqua);
            this.Controls.Add(this.grpBandau);
            this.Controls.Add(this.btCapnhat);
            this.Controls.Add(this.txtHoten);
            this.Controls.Add(this.lblHoten);
            this.Controls.Add(this.lblTitle);
            this.Name = "frmSinhvien";
            this.Text = "Quản lý sinh viên";
            this.grpBandau.ResumeLayout(false);
            this.grpKetqua.ResumeLayout(false);
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion

        private System.Windows.Forms.Label lblTitle;
        private System.Windows.Forms.Label lblHoten;
        private System.Windows.Forms.TextBox txtHoten;
        private System.Windows.Forms.Button btCapnhat;
        private System.Windows.Forms.GroupBox grpBandau;
        private System.Windows.Forms.ListBox lstBandau;
        private System.Windows.Forms.GroupBox grpKetqua;
        private System.Windows.Forms.ListBox lstKetqua;
        private System.Windows.Forms.Button btTraisangphai;
        private System.Windows.Forms.Button btPhaisangtrai;
        private System.Windows.Forms.Button btTatcatraisangphai;
        private System.Windows.Forms.Button btTatcaphaisangtrai;
        private System.Windows.Forms.Button btXoa;
        private System.Windows.Forms.Button btKetthuc;
    }
}