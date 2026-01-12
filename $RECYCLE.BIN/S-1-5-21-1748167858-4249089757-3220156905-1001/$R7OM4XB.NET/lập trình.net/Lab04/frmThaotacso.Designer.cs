namespace Lab04
{
    partial class frmThaotacso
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
            this.components = new System.ComponentModel.Container();
            this.lblNhap = new System.Windows.Forms.Label();
            this.txtSonguyen = new System.Windows.Forms.TextBox();
            this.btCapnhat = new System.Windows.Forms.Button();
            this.lstKetqua = new System.Windows.Forms.ListBox();
            this.grpChucnang = new System.Windows.Forms.GroupBox();
            this.btXoaphantucuoi = new System.Windows.Forms.Button();
            this.btXoaphantudau = new System.Windows.Forms.Button();
            this.btXoaphantudangchon = new System.Windows.Forms.Button();
            this.btLecuoi = new System.Windows.Forms.Button();
            this.btChonchandau = new System.Windows.Forms.Button();
            this.btTang2 = new System.Windows.Forms.Button();
            this.btKetthuc = new System.Windows.Forms.Button();
            this.errSonguyen = new System.Windows.Forms.ErrorProvider(this.components);
            this.grpChucnang.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)(this.errSonguyen)).BeginInit();
            this.SuspendLayout();
            // 
            // lblNhap
            // 
            this.lblNhap.AutoSize = true;
            this.lblNhap.Location = new System.Drawing.Point(14, 18);
            this.lblNhap.Name = "lblNhap";
            this.lblNhap.Size = new System.Drawing.Size(108, 16);
            this.lblNhap.TabIndex = 0;
            this.lblNhap.Text = "Nhập số nguyên:";
            // 
            // txtSonguyen
            // 
            this.txtSonguyen.Location = new System.Drawing.Point(144, 15);
            this.txtSonguyen.Name = "txtSonguyen";
            this.txtSonguyen.Size = new System.Drawing.Size(260, 22);
            this.txtSonguyen.TabIndex = 1;
            this.txtSonguyen.TextChanged += new System.EventHandler(this.txtSonguyen_TextChanged);
            this.txtSonguyen.KeyDown += new System.Windows.Forms.KeyEventHandler(this.txtSonguyen_KeyDown);
            this.txtSonguyen.KeyPress += new System.Windows.Forms.KeyPressEventHandler(this.txtSonguyen_KeyPress);
            // 
            // btCapnhat
            // 
            this.btCapnhat.Location = new System.Drawing.Point(422, 12);
            this.btCapnhat.Name = "btCapnhat";
            this.btCapnhat.Size = new System.Drawing.Size(92, 28);
            this.btCapnhat.TabIndex = 2;
            this.btCapnhat.Text = "Cập nhật";
            this.btCapnhat.UseVisualStyleBackColor = false;
            this.btCapnhat.Click += new System.EventHandler(this.btCapnhat_Click);
            // 
            // lstKetqua
            // 
            this.lstKetqua.FormattingEnabled = true;
            this.lstKetqua.ItemHeight = 16;
            this.lstKetqua.Location = new System.Drawing.Point(17, 54);
            this.lstKetqua.Name = "lstKetqua";
            this.lstKetqua.SelectionMode = System.Windows.Forms.SelectionMode.MultiExtended;
            this.lstKetqua.Size = new System.Drawing.Size(387, 276);
            this.lstKetqua.TabIndex = 3;
            this.lstKetqua.SelectedIndexChanged += new System.EventHandler(this.lstKetqua_SelectedIndexChanged);
            // 
            // grpChucnang
            // 
            this.grpChucnang.Controls.Add(this.btXoaphantucuoi);
            this.grpChucnang.Controls.Add(this.btXoaphantudau);
            this.grpChucnang.Controls.Add(this.btXoaphantudangchon);
            this.grpChucnang.Controls.Add(this.btLecuoi);
            this.grpChucnang.Controls.Add(this.btChonchandau);
            this.grpChucnang.Controls.Add(this.btTang2);
            this.grpChucnang.Location = new System.Drawing.Point(422, 54);
            this.grpChucnang.Name = "grpChucnang";
            this.grpChucnang.Size = new System.Drawing.Size(300, 276);
            this.grpChucnang.TabIndex = 4;
            this.grpChucnang.TabStop = false;
            this.grpChucnang.Text = "Chức năng";
            // 
            // btXoaphantucuoi
            // 
            this.btXoaphantucuoi.Location = new System.Drawing.Point(22, 230);
            this.btXoaphantucuoi.Name = "btXoaphantucuoi";
            this.btXoaphantucuoi.Size = new System.Drawing.Size(256, 30);
            this.btXoaphantucuoi.TabIndex = 5;
            this.btXoaphantucuoi.Text = "Xóa phần tử cuối";
            this.btXoaphantucuoi.UseVisualStyleBackColor = false;
            this.btXoaphantucuoi.Click += new System.EventHandler(this.btXoaphantucuoi_Click);
            // 
            // btXoaphantudau
            // 
            this.btXoaphantudau.Location = new System.Drawing.Point(22, 190);
            this.btXoaphantudau.Name = "btXoaphantudau";
            this.btXoaphantudau.Size = new System.Drawing.Size(256, 30);
            this.btXoaphantudau.TabIndex = 4;
            this.btXoaphantudau.Text = "Xóa phần tử đầu";
            this.btXoaphantudau.UseVisualStyleBackColor = false;
            this.btXoaphantudau.Click += new System.EventHandler(this.btXoaphantudau_Click);
            // 
            // btXoaphantudangchon
            // 
            this.btXoaphantudangchon.Location = new System.Drawing.Point(22, 150);
            this.btXoaphantudangchon.Name = "btXoaphantudangchon";
            this.btXoaphantudangchon.Size = new System.Drawing.Size(256, 30);
            this.btXoaphantudangchon.TabIndex = 3;
            this.btXoaphantudangchon.Text = "Xóa phần tử đang chọn";
            this.btXoaphantudangchon.UseVisualStyleBackColor = false;
            this.btXoaphantudangchon.Click += new System.EventHandler(this.btXoaphantudangchon_Click);
            // 
            // btLecuoi
            // 
            this.btLecuoi.Location = new System.Drawing.Point(22, 110);
            this.btLecuoi.Name = "btLecuoi";
            this.btLecuoi.Size = new System.Drawing.Size(256, 30);
            this.btLecuoi.TabIndex = 2;
            this.btLecuoi.Text = "Chọn số lẻ cuối";
            this.btLecuoi.UseVisualStyleBackColor = false;
            this.btLecuoi.Click += new System.EventHandler(this.btLecuoi_Click);
            // 
            // btChonchandau
            // 
            this.btChonchandau.Location = new System.Drawing.Point(22, 70);
            this.btChonchandau.Name = "btChonchandau";
            this.btChonchandau.Size = new System.Drawing.Size(256, 30);
            this.btChonchandau.TabIndex = 1;
            this.btChonchandau.Text = "Chọn số chẵn đầu";
            this.btChonchandau.UseVisualStyleBackColor = false;
            this.btChonchandau.Click += new System.EventHandler(this.btChonchandau_Click);
            // 
            // btTang2
            // 
            this.btTang2.Location = new System.Drawing.Point(22, 30);
            this.btTang2.Name = "btTang2";
            this.btTang2.Size = new System.Drawing.Size(256, 30);
            this.btTang2.TabIndex = 0;
            this.btTang2.Text = "Tăng mỗi phần tử lên 2";
            this.btTang2.UseVisualStyleBackColor = false;
            this.btTang2.Click += new System.EventHandler(this.btTang2_Click);
            // 
            // btKetthuc
            // 
            this.btKetthuc.Location = new System.Drawing.Point(17, 344);
            this.btKetthuc.Name = "btKetthuc";
            this.btKetthuc.Size = new System.Drawing.Size(679, 32);
            this.btKetthuc.TabIndex = 5;
            this.btKetthuc.Text = "Kết thúc";
            this.btKetthuc.UseVisualStyleBackColor = false;
            this.btKetthuc.Click += new System.EventHandler(this.btKettuc_Click);
            // 
            // errSonguyen
            // 
            this.errSonguyen.ContainerControl = this;
            // 
            // frmThaotacso
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(8F, 16F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.BackColor = System.Drawing.Color.Cornsilk;
            this.ClientSize = new System.Drawing.Size(757, 391);
            this.Controls.Add(this.btKetthuc);
            this.Controls.Add(this.grpChucnang);
            this.Controls.Add(this.lstKetqua);
            this.Controls.Add(this.btCapnhat);
            this.Controls.Add(this.txtSonguyen);
            this.Controls.Add(this.lblNhap);
            this.Name = "frmThaotacso";
            this.Text = "Thao tác số";
            this.FormClosing += new System.Windows.Forms.FormClosingEventHandler(this.frmThaotacso_FormClosing);
            this.grpChucnang.ResumeLayout(false);
            ((System.ComponentModel.ISupportInitialize)(this.errSonguyen)).EndInit();
            this.ResumeLayout(false);
            this.PerformLayout();

        }

        #endregion

        private System.Windows.Forms.Label lblNhap;
        private System.Windows.Forms.TextBox txtSonguyen;
        private System.Windows.Forms.Button btCapnhat;
        private System.Windows.Forms.ListBox lstKetqua;
        private System.Windows.Forms.GroupBox grpChucnang;
        private System.Windows.Forms.Button btTang2;
        private System.Windows.Forms.Button btChonchandau;
        private System.Windows.Forms.Button btLecuoi;
        private System.Windows.Forms.Button btXoaphantudangchon;
        private System.Windows.Forms.Button btXoaphantudau;
        private System.Windows.Forms.Button btXoaphantucuoi;
        private System.Windows.Forms.Button btKetthuc;
        private System.Windows.Forms.ErrorProvider errSonguyen;
    }
}