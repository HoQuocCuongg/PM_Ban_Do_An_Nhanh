namespace Lab03
{
    partial class Form1
    {
        private System.ComponentModel.IContainer components = null;

        // Controls
        private System.Windows.Forms.Label lblSecurityCode;
        private System.Windows.Forms.TextBox txtSecurityCode;
        private System.Windows.Forms.Panel pnlKeypadOuter;
        private System.Windows.Forms.Panel pnlKeypadInner;
        private System.Windows.Forms.ListBox lbxAccessLog;
        private System.Windows.Forms.Label lblAccessLog;
        private System.Windows.Forms.Button btnEnter;
        private System.Windows.Forms.Button btnClear;
        private System.Windows.Forms.Button btn0;
        private System.Windows.Forms.Button btn1;
        private System.Windows.Forms.Button btn2;
        private System.Windows.Forms.Button btn3;
        private System.Windows.Forms.Button btn4;
        private System.Windows.Forms.Button btn5;
        private System.Windows.Forms.Button btn6;
        private System.Windows.Forms.Button btn7;
        private System.Windows.Forms.Button btn8;
        private System.Windows.Forms.Button btn9;

        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        private void InitializeComponent()
        {
            this.components = new System.ComponentModel.Container();
            this.lblSecurityCode = new System.Windows.Forms.Label();
            this.txtSecurityCode = new System.Windows.Forms.TextBox();
            this.pnlKeypadOuter = new System.Windows.Forms.Panel();
            this.pnlKeypadInner = new System.Windows.Forms.Panel();
            this.lbxAccessLog = new System.Windows.Forms.ListBox();
            this.lblAccessLog = new System.Windows.Forms.Label();
            this.btnEnter = new System.Windows.Forms.Button();
            this.btnClear = new System.Windows.Forms.Button();
            this.btn0 = new System.Windows.Forms.Button();
            this.btn1 = new System.Windows.Forms.Button();
            this.btn2 = new System.Windows.Forms.Button();
            this.btn3 = new System.Windows.Forms.Button();
            this.btn4 = new System.Windows.Forms.Button();
            this.btn5 = new System.Windows.Forms.Button();
            this.btn6 = new System.Windows.Forms.Button();
            this.btn7 = new System.Windows.Forms.Button();
            this.btn8 = new System.Windows.Forms.Button();
            this.btn9 = new System.Windows.Forms.Button();
            this.SuspendLayout();
            // 
            // lblSecurityCode
            // 
            this.lblSecurityCode.AutoSize = true;
            this.lblSecurityCode.Location = new System.Drawing.Point(20, 14);
            this.lblSecurityCode.Name = "lblSecurityCode";
            this.lblSecurityCode.Size = new System.Drawing.Size(96, 17);
            this.lblSecurityCode.TabIndex = 0;
            this.lblSecurityCode.Text = "Security code";
            // 
            // txtSecurityCode
            // 
            this.txtSecurityCode.Location = new System.Drawing.Point(140, 11);
            this.txtSecurityCode.Name = "txtSecurityCode";
            this.txtSecurityCode.ReadOnly = true;
            this.txtSecurityCode.PasswordChar = '*';
            this.txtSecurityCode.Size = new System.Drawing.Size(140, 22);
            this.txtSecurityCode.TabIndex = 1;
            this.txtSecurityCode.TextAlign = System.Windows.Forms.HorizontalAlignment.Center;
            // 
            // pnlKeypadOuter
            // 
            this.pnlKeypadOuter.Location = new System.Drawing.Point(60, 45);
            this.pnlKeypadOuter.Name = "pnlKeypadOuter";
            this.pnlKeypadOuter.Size = new System.Drawing.Size(280, 190);
            this.pnlKeypadOuter.TabIndex = 2;
            this.pnlKeypadOuter.BackColor = System.Drawing.SystemColors.Control;
            // 
            // pnlKeypadInner
            // 
            this.pnlKeypadInner.Location = new System.Drawing.Point(6, 6);
            this.pnlKeypadInner.Name = "pnlKeypadInner";
            this.pnlKeypadInner.Size = new System.Drawing.Size(268, 178);
            this.pnlKeypadInner.TabIndex = 3;
            this.pnlKeypadInner.BackColor = System.Drawing.Color.WhiteSmoke;
            // 
            // Button font and explicit positions
            // 
            System.Drawing.Font digitFont = new System.Drawing.Font("Microsoft Sans Serif", 9F, System.Drawing.FontStyle.Bold, System.Drawing.GraphicsUnit.Point, ((byte)(0)));

            // Row 0
            this.btn1.Size = new System.Drawing.Size(50, 40);
            this.btn1.Location = new System.Drawing.Point(10, 10);
            this.btn1.Name = "btn1";
            this.btn1.Text = "1";
            this.btn1.Font = digitFont;
            this.btn1.UseVisualStyleBackColor = true;
            this.btn1.Click += new System.EventHandler(this.DigitButton_Click);

            this.btn2.Size = new System.Drawing.Size(50, 40);
            this.btn2.Location = new System.Drawing.Point(80, 10);
            this.btn2.Name = "btn2";
            this.btn2.Text = "2";
            this.btn2.Font = digitFont;
            this.btn2.UseVisualStyleBackColor = true;
            this.btn2.Click += new System.EventHandler(this.DigitButton_Click);

            this.btn3.Size = new System.Drawing.Size(50, 40);
            this.btn3.Location = new System.Drawing.Point(150, 10);
            this.btn3.Name = "btn3";
            this.btn3.Text = "3";
            this.btn3.Font = digitFont;
            this.btn3.UseVisualStyleBackColor = true;
            this.btn3.Click += new System.EventHandler(this.DigitButton_Click);

            this.btnClear.Size = new System.Drawing.Size(50, 40);
            this.btnClear.Location = new System.Drawing.Point(220, 10);
            this.btnClear.Name = "btnClear";
            this.btnClear.Text = "C";
            this.btnClear.Font = digitFont;
            this.btnClear.BackColor = System.Drawing.Color.Gold;
            this.btnClear.UseVisualStyleBackColor = false;
            this.btnClear.Click += new System.EventHandler(this.btnClear_Click);

            // Row 1
            this.btn4.Size = new System.Drawing.Size(50, 40);
            this.btn4.Location = new System.Drawing.Point(10, 60);
            this.btn4.Name = "btn4";
            this.btn4.Text = "4";
            this.btn4.Font = digitFont;
            this.btn4.UseVisualStyleBackColor = true;
            this.btn4.Click += new System.EventHandler(this.DigitButton_Click);

            this.btn5.Size = new System.Drawing.Size(50, 40);
            this.btn5.Location = new System.Drawing.Point(80, 60);
            this.btn5.Name = "btn5";
            this.btn5.Text = "5";
            this.btn5.Font = digitFont;
            this.btn5.UseVisualStyleBackColor = true;
            this.btn5.Click += new System.EventHandler(this.DigitButton_Click);

            this.btn6.Size = new System.Drawing.Size(50, 40);
            this.btn6.Location = new System.Drawing.Point(150, 60);
            this.btn6.Name = "btn6";
            this.btn6.Text = "6";
            this.btn6.Font = digitFont;
            this.btn6.UseVisualStyleBackColor = true;
            this.btn6.Click += new System.EventHandler(this.DigitButton_Click);

            this.btnEnter.Size = new System.Drawing.Size(50, 40);
            this.btnEnter.Location = new System.Drawing.Point(220, 60);
            this.btnEnter.Name = "btnEnter";
            this.btnEnter.Text = "#";
            this.btnEnter.Font = digitFont;
            this.btnEnter.BackColor = System.Drawing.Color.FromArgb(220, 200, 235);
            this.btnEnter.UseVisualStyleBackColor = false;
            this.btnEnter.Click += new System.EventHandler(this.btnEnter_Click);

            // Row 2
            this.btn7.Size = new System.Drawing.Size(50, 40);
            this.btn7.Location = new System.Drawing.Point(10, 110);
            this.btn7.Name = "btn7";
            this.btn7.Text = "7";
            this.btn7.Font = digitFont;
            this.btn7.UseVisualStyleBackColor = true;
            this.btn7.Click += new System.EventHandler(this.DigitButton_Click);

            this.btn8.Size = new System.Drawing.Size(50, 40);
            this.btn8.Location = new System.Drawing.Point(80, 110);
            this.btn8.Name = "btn8";
            this.btn8.Text = "8";
            this.btn8.Font = digitFont;
            this.btn8.UseVisualStyleBackColor = true;
            this.btn8.Click += new System.EventHandler(this.DigitButton_Click);

            this.btn9.Size = new System.Drawing.Size(50, 40);
            this.btn9.Location = new System.Drawing.Point(150, 110);
            this.btn9.Name = "btn9";
            this.btn9.Text = "9";
            this.btn9.Font = digitFont;
            this.btn9.UseVisualStyleBackColor = true;
            this.btn9.Click += new System.EventHandler(this.DigitButton_Click);

            this.btn0.Size = new System.Drawing.Size(50, 40);
            this.btn0.Location = new System.Drawing.Point(220, 110);
            this.btn0.Name = "btn0";
            this.btn0.Text = "0";
            this.btn0.Font = digitFont;
            this.btn0.UseVisualStyleBackColor = true;
            this.btn0.Click += new System.EventHandler(this.DigitButton_Click);

            // add buttons to inner panel
            this.pnlKeypadInner.Controls.Add(this.btn1);
            this.pnlKeypadInner.Controls.Add(this.btn2);
            this.pnlKeypadInner.Controls.Add(this.btn3);
            this.pnlKeypadInner.Controls.Add(this.btn4);
            this.pnlKeypadInner.Controls.Add(this.btn5);
            this.pnlKeypadInner.Controls.Add(this.btn6);
            this.pnlKeypadInner.Controls.Add(this.btn7);
            this.pnlKeypadInner.Controls.Add(this.btn8);
            this.pnlKeypadInner.Controls.Add(this.btn9);
            this.pnlKeypadInner.Controls.Add(this.btn0);
            this.pnlKeypadInner.Controls.Add(this.btnClear);
            this.pnlKeypadInner.Controls.Add(this.btnEnter);

            // add inner panel to outer panel
            this.pnlKeypadOuter.Controls.Add(this.pnlKeypadInner);

            // 
            // lblAccessLog
            // 
            this.lblAccessLog.AutoSize = true;
            this.lblAccessLog.Location = new System.Drawing.Point(20, 255);
            this.lblAccessLog.Name = "lblAccessLog";
            this.lblAccessLog.Size = new System.Drawing.Size(77, 17);
            this.lblAccessLog.TabIndex = 4;
            this.lblAccessLog.Text = "Access log:";
            // 
            // lbxAccessLog
            // 
            this.lbxAccessLog.FormattingEnabled = true;
            this.lbxAccessLog.ItemHeight = 16;
            this.lbxAccessLog.Location = new System.Drawing.Point(20, 275);
            this.lbxAccessLog.Name = "lbxAccessLog";
            this.lbxAccessLog.Size = new System.Drawing.Size(380, 148);
            this.lbxAccessLog.TabIndex = 5;

            // 
            // Form1
            // 
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(420, 500);
            this.Controls.Add(this.lblSecurityCode);
            this.Controls.Add(this.txtSecurityCode);
            this.Controls.Add(this.pnlKeypadOuter);
            this.Controls.Add(this.lblAccessLog);
            this.Controls.Add(this.lbxAccessLog);
            this.Name = "Form1";
            this.Text = "Security Panel";
            this.ResumeLayout(false);
            this.PerformLayout();
        }

        #endregion
    }
}

