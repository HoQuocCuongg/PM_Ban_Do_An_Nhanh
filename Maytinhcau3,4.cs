using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using System.IO;

namespace Lab03
{
    public partial class Form1 : Form
    {
        // valid access codes
        private readonly HashSet<string> validCodes = new HashSet<string>
        {
            "1645","1689","8345","9998","1006","1008"
        };

        private readonly string logFilePath;

        public Form1()
        {
            InitializeComponent();

            // enable form-level key handling
            this.KeyPreview = true;
            this.KeyDown += Form1_KeyDown;

            // prepare log file path in application folder
            logFilePath = Path.Combine(Application.StartupPath, "access_log.txt");
        }

        // common handler for digit buttons
        private void DigitButton_Click(object sender, EventArgs e)
        {
            if (sender is Button b)
            {
                txtSecurityCode.Text += b.Text;
            }
        }

        private void btnClear_Click(object sender, EventArgs e)
        {
            txtSecurityCode.Text = string.Empty;
        }

        private void btnEnter_Click(object sender, EventArgs e)
        {
            string code = txtSecurityCode.Text;
            string timestamp = DateTime.Now.ToString("dd/MM/yyyy h:mm:ss tt");
            string logMessage;

            if (string.IsNullOrEmpty(code) || code.Length == 1)
            {
                logMessage = $"{timestamp}  Restricted Access!";
            }
            else if (validCodes.Contains(code))
            {
                logMessage = $"{timestamp}  {GetGroupForCode(code)}";
            }
            else
            {
                logMessage = $"{timestamp}  Access denied";
            }

            AddLog(logMessage);
            AppendLogToFile(logMessage);

            txtSecurityCode.Text = string.Empty;
        }

        private void AddLog(string text)
        {
            lbxAccessLog.Items.Add(text);
            if (lbxAccessLog.Items.Count > 0)
                lbxAccessLog.TopIndex = lbxAccessLog.Items.Count - 1;
        }

        private void AppendLogToFile(string text)
        {
            try
            {
                File.AppendAllText(logFilePath, text + Environment.NewLine);
            }
            catch
            {
                // ignore file IO errors for now
            }
        }

        private string GetGroupForCode(string code)
        {
            switch (code)
            {
                case "1645":
                case "1689":
                    return "Technicians";
                case "8345":
                    return "Custodians";
                case "9998":
                case "1006":
                case "1008":
                    return "Scientists";
                default:
                    return "Unknown";
            }
        }

        // handle keyboard input for digits and Enter/Clear
        private void Form1_KeyDown(object sender, KeyEventArgs e)
        {
            // map D0-D9 and NumPad0-9
            if (e.KeyCode >= Keys.D0 && e.KeyCode <= Keys.D9)
            {
                // Keys.D0..D9 correspond to characters '0'..'9' when no shift
                char c = (char)('0' + (e.KeyCode - Keys.D0));
                txtSecurityCode.Text += c;
                e.Handled = true;
            }
            else if (e.KeyCode >= Keys.NumPad0 && e.KeyCode <= Keys.NumPad9)
            {
                char c = (char)('0' + (e.KeyCode - Keys.NumPad0));
                txtSecurityCode.Text += c;
                e.Handled = true;
            }
            else if (e.KeyCode == Keys.Enter)
            {
                // trigger Enter button
                btnEnter_Click(this, EventArgs.Empty);
                e.Handled = true;
            }
            else if (e.KeyCode == Keys.Back)
            {
                // backspace: remove last char
                if (!string.IsNullOrEmpty(txtSecurityCode.Text))
                {
                    txtSecurityCode.Text = txtSecurityCode.Text.Substring(0, txtSecurityCode.Text.Length - 1);
                }
                e.Handled = true;
            }
            else if (e.KeyCode == Keys.Escape)
            {
                // ESC -> clear
                btnClear_Click(this, EventArgs.Empty);
                e.Handled = true;
            }
        }
    }
}
