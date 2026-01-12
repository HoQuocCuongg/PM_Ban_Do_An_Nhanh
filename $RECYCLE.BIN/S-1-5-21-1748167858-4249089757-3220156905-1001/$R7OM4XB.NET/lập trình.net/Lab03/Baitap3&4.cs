using System;
using System.IO;
using System.Windows.Forms;

namespace Lab03
{
    public partial class Baitap3 : Form
    {
        private readonly string _logFilePath;

        public Baitap3()
        {
            InitializeComponent();

            _logFilePath = Path.Combine(AppDomain.CurrentDomain.BaseDirectory, "access_log.txt");
            KeyPreview = true;
            KeyPress += Baitap3_KeyPress;
            KeyDown += Baitap3_KeyDown;
        }

        private void BtnNumber_Click(object sender, EventArgs e)
        {
            if (sender is Button button)
            {
                if (txtSecurityCode.Text.Length >= 4)
                {
                    return;
                }

                txtSecurityCode.Text += button.Text;
            }
        }

        private void BtnC_Click(object sender, EventArgs e)
        {
            txtSecurityCode.Clear();
        }

        private void BtnSharp_Click(object sender, EventArgs e)
        {
            string code = txtSecurityCode.Text.Trim();
            if (string.IsNullOrEmpty(code))
            {
                return;
            }

            string timestamp = DateTime.Now.ToString("dd/MM/yyyy h:mm:ss tt");
            string logEntry;

            if (code.Length == 1)
            {
                logEntry = $"{timestamp}  Restricted Access";
            }
            else
            {
                string group;
                switch (code)
                {
                    case "1645":
                    case "1689":
                        group = "Technicians";
                        break;
                    case "8345":
                        group = "Custodians";
                        break;
                    case "9998":
                    case "1006":
                    case "1007":
                    case "1008":
                        group = "Scientists";
                        break;
                    default:
                        group = null;
                        break;
                }

                logEntry = group != null
                    ? $"{timestamp}  {group}"
                    : $"{timestamp}  Access denied";
            }

            lbxAccessLog.Items.Add(logEntry);
            AppendLogToFile(logEntry);
            txtSecurityCode.Clear();
        }

        private void AppendLogToFile(string logEntry)
        {
            try
            {
                File.AppendAllText(_logFilePath, logEntry + Environment.NewLine);
            }
            catch
            {
            }
        }

        private void Baitap3_KeyPress(object sender, KeyPressEventArgs e)
        {
            if (char.IsDigit(e.KeyChar))
            {
                if (txtSecurityCode.Text.Length < 4)
                {
                    txtSecurityCode.Text += e.KeyChar;
                }

                e.Handled = true;
            }
            else if (e.KeyChar == (char)Keys.Enter)
            {
                BtnSharp_Click(btnSharp, EventArgs.Empty);
                e.Handled = true;
            }
        }

        private void Baitap3_KeyDown(object sender, KeyEventArgs e)
        {
            if (e.KeyCode == Keys.Back)
            {
                if (txtSecurityCode.Text.Length > 0)
                {
                    txtSecurityCode.Text = txtSecurityCode.Text.Substring(0, txtSecurityCode.Text.Length - 1);
                }

                e.Handled = true;
            }
            else if (e.KeyCode == Keys.Escape)
            {
                txtSecurityCode.Clear();
                e.Handled = true;
            }
        }

        private void lbxAccessLog_SelectedIndexChanged(object sender, EventArgs e)
        {

        }

        private void Baitap3_Load(object sender, EventArgs e)
        {

        }

        private void txtSecurityCode_TextChanged(object sender, EventArgs e)
        {
            
        }
    }
}
