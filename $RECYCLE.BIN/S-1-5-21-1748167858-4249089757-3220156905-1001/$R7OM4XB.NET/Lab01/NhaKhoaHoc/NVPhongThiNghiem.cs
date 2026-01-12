using System;

namespace ConsoleApp1
{
    public class NVPhongThiNghiem : NhanVien
    {
        private double LuongThang;

        public override void Nhap()
        {
            base.Nhap(); // Nhập họ tên, năm sinh
            Console.Write(" - Luong khoan (thang): ");
            LuongThang = double.Parse(Console.ReadLine());
        }

        public override void Xuat()
        {
            base.Xuat();
            Console.WriteLine($" | Luong thang: {LuongThang}");
        }

        public override double TinhLuong()
        {
            return LuongThang;
        }
    }
}