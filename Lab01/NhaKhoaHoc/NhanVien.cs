using System;

namespace ConsoleApp1 // Đảm bảo trùng tên Project
{
    public abstract class NhanVien
    {
        protected string HoTen;
        protected int NamSinh;
        protected string BangCap;

        // Hàm nhập cơ bản
        public virtual void Nhap()
        {
            Console.Write(" - Ho ten: ");
            HoTen = Console.ReadLine();
            Console.Write(" - Nam sinh: ");
            NamSinh = int.Parse(Console.ReadLine());
            Console.Write(" - Bang cap: ");
            BangCap = Console.ReadLine();
        }

        // Hàm xuất cơ bản
        public virtual void Xuat()
        {
            Console.Write($"Ho ten: {HoTen} | Nam sinh: {NamSinh} | Bang cap: {BangCap}");
        }

        // Phương thức trừu tượng tính lương (các con phải tự định nghĩa)
        public abstract double TinhLuong();
    }
}