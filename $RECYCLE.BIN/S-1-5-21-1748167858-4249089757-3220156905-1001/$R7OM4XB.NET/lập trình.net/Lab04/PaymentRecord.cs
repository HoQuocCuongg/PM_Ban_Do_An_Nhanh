using System.Globalization;

namespace Lab04
{
    internal sealed class PaymentRecord
    {
        public string CustomerName { get; set; }
        public decimal Total { get; set; }

        public override string ToString()
        {
            var viVn = CultureInfo.GetCultureInfo("vi-VN");
            return (CustomerName ?? string.Empty).Trim() + " - $" + Total.ToString("N0", viVn);
        }
    }
}
