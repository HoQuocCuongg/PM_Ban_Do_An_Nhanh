using System;

namespace ConsoleApp1
{
    public class NhaQuanLy : NhanVien
    {
        protected string ChucVu;
        protected int SoNgayCong;
        protected double BacLuong;

        public override void Nhap()
        {
            base.Nhap(); // Gọi nhập họ tên, năm sinh...
            Console.Write(" - Chuc vu: ");
            ChucVu = Console.ReadLine();
            Console.Write(" - So ngay cong: ");
            SoNgayCong = int.Parse(Console.ReadLine());
            Console.Write(" - Bac luong: ");
            BacLuong = double.Parse(Console.ReadLine());
        }

        public override void Xuat()
        {
            base.Xuat();
            Console.Write($" | Chuc Vu: {ChucVu} | Ngay Cong: {SoNgayCong} | Bac Luong: {BacLuong}");
        }

        public override double TinhLuong()
        {
            return SoNgayCong * BacLuong;
        }
    }
}