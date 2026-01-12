using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Globalization;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using System.IO;
using System.Xml.Linq;

namespace Lab04
{
    public partial class DentalPaymentApp : Form
    {
        private const string PricesFileName = "service_prices.xml";
        private ServicePrices _prices;

        public DentalPaymentApp()
        {
            InitializeComponent();
        }

        private void DentalPaymentApp_Load(object sender, EventArgs e)
        {
            LoadPricesAndRefreshUi();

            grpPrices.Visible = false;
            lstPayments.Visible = true;
            lstPayments.BringToFront();
        }

        private string PricesFilePath => Path.Combine(AppDomain.CurrentDomain.BaseDirectory, PricesFileName);

        private void LoadPricesAndRefreshUi()
        {
            _prices = ServicePrices.Load(PricesFilePath);

            var viVn = CultureInfo.GetCultureInfo("vi-VN");
            lblCleanCost.Text = "$" + _prices.Clean.ToString("N0", viVn);
            lblWhiteningCost.Text = "$" + _prices.Whitening.ToString("N0", viVn);
            lblXRayCost.Text = "$" + _prices.XRay.ToString("N0", viVn);
            lblFillCost.Text = "$" + _prices.FillingUnit.ToString("N0", viVn) + "/cái";

            LoadPricesToEditor();
        }

        private void LoadPricesToEditor()
        {
            if (_prices == null)
            {
                return;
            }

            if (numPriceClean == null)
            {
                return;
            }

            numPriceClean.Value = ClampToNumericUpDown(numPriceClean, _prices.Clean);
            numPriceWhitening.Value = ClampToNumericUpDown(numPriceWhitening, _prices.Whitening);
            numPriceXRay.Value = ClampToNumericUpDown(numPriceXRay, _prices.XRay);
            numPriceFillingUnit.Value = ClampToNumericUpDown(numPriceFillingUnit, _prices.FillingUnit);
        }

        private static decimal ClampToNumericUpDown(NumericUpDown control, decimal value)
        {
            if (value < control.Minimum)
            {
                return control.Minimum;
            }

            if (value > control.Maximum)
            {
                return control.Maximum;
            }

            return value;
        }

        private void btnExit_Click(object sender, EventArgs e)
        {
            Close();
        }

        private void btnCalc_Click(object sender, EventArgs e)
        {
            GetPay();
        }

        private void GetPay()
        {
            if (string.IsNullOrWhiteSpace(txtName.Text))
            {
                MessageBox.Show("Vui lòng nhập tên khách hàng!", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                txtName.Focus();
                return;
            }

            if (_prices == null)
            {
                LoadPricesAndRefreshUi();
            }

            var total = 0m;

            if (chkClean.Checked)
            {
                total += _prices.Clean;
            }

            if (chkWhitening.Checked)
            {
                total += _prices.Whitening;
            }

            if (chkXRay.Checked)
            {
                total += _prices.XRay;
            }

            total += numFilling.Value * _prices.FillingUnit;

            var viVn = CultureInfo.GetCultureInfo("vi-VN");
            txtTotal.Text = "$" + total.ToString("N0", viVn);

            var record = new PaymentRecord
            {
                CustomerName = txtName.Text.Trim(),
                Total = total,
            };
            lstPayments.Items.Add(record);
        }

        private void lblWhiteningCost_Click(object sender, EventArgs e)
        {

        }

        private void lblXRayCost_Click(object sender, EventArgs e)
        {

        }

        private void btnSave_Click(object sender, EventArgs e)
        {
            if (lstPayments.Items.Count == 0)
            {
                MessageBox.Show("Danh sách trống.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }

            using (var dialog = new SaveFileDialog())
            {
                dialog.Filter = "XML Files (*.xml)|*.xml|All Files (*.*)|*.*";
                dialog.Title = "Lưu thông tin tính tiền";
                dialog.FileName = "payments.xml";

                if (dialog.ShowDialog(this) != DialogResult.OK)
                {
                    return;
                }

                SavePaymentsToXml(dialog.FileName);
            }
        }

        private void btnLoad_Click(object sender, EventArgs e)
        {
            using (var dialog = new OpenFileDialog())
            {
                dialog.Filter = "XML Files (*.xml)|*.xml|All Files (*.*)|*.*";
                dialog.Title = "Đọc thông tin tính tiền";

                if (dialog.ShowDialog(this) != DialogResult.OK)
                {
                    return;
                }

                LoadPaymentsFromXml(dialog.FileName);
            }
        }

        private void SavePaymentsToXml(string filePath)
        {
            var payments = new XElement("Payments");

            foreach (var item in lstPayments.Items)
            {
                if (item is PaymentRecord record)
                {
                    payments.Add(new XElement("Payment",
                        new XElement(nameof(PaymentRecord.CustomerName), record.CustomerName ?? string.Empty),
                        new XElement(nameof(PaymentRecord.Total), record.Total.ToString(CultureInfo.InvariantCulture))
                    ));
                }
                else
                {
                    payments.Add(new XElement("Payment",
                        new XElement(nameof(PaymentRecord.CustomerName), item?.ToString() ?? string.Empty),
                        new XElement(nameof(PaymentRecord.Total), 0m.ToString(CultureInfo.InvariantCulture))
                    ));
                }
            }

            var doc = new XDocument(payments);
            doc.Save(filePath);
        }

        private void LoadPaymentsFromXml(string filePath)
        {
            var doc = XDocument.Load(filePath);
            var root = doc.Element("Payments");
            if (root == null)
            {
                MessageBox.Show("File không đúng định dạng XML.", "Thông báo", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }

            lstPayments.Items.Clear();
            foreach (var paymentEl in root.Elements("Payment"))
            {
                var name = paymentEl.Element(nameof(PaymentRecord.CustomerName))?.Value ?? string.Empty;
                var totalText = paymentEl.Element(nameof(PaymentRecord.Total))?.Value ?? "0";
                decimal.TryParse(totalText, NumberStyles.Number, CultureInfo.InvariantCulture, out var total);

                lstPayments.Items.Add(new PaymentRecord
                {
                    CustomerName = name,
                    Total = total,
                });
            }
        }

        private void btnOptions_Click(object sender, EventArgs e)
        {
            var showPrices = !grpPrices.Visible;

            grpPrices.Visible = showPrices;
            lstPayments.Visible = !showPrices;

            if (showPrices)
            {
                grpPrices.BringToFront();
                LoadPricesToEditor();
            }
            else
            {
                lstPayments.BringToFront();
            }
        }

        private void btnPricesSave_Click(object sender, EventArgs e)
        {
            var newPrices = new ServicePrices
            {
                Clean = numPriceClean.Value,
                Whitening = numPriceWhitening.Value,
                XRay = numPriceXRay.Value,
                FillingUnit = numPriceFillingUnit.Value,
            };

            newPrices.Save(PricesFilePath);
            LoadPricesAndRefreshUi();

            grpPrices.Visible = false;
            lstPayments.Visible = true;
            lstPayments.BringToFront();
        }

        private void btnPricesCancel_Click(object sender, EventArgs e)
        {
            grpPrices.Visible = false;
            lstPayments.Visible = true;
            LoadPricesToEditor();
            lstPayments.BringToFront();
        }
    }
}
