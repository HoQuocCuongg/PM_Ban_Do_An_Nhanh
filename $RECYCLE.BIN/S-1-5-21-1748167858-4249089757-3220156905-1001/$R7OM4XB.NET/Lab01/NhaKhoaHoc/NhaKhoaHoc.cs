using System;

namespace ConsoleApp1
{
    public class NhaKhoaHoc : NhaQuanLy
    {
        private int SoBaiBao;

        public override void Nhap()
        {
            // Nhập hết thông tin của Quản lý (Họ tên -> Bậc lương)
            base.Nhap();
            Console.Write(" - So bai bao cong bo: ");
            SoBaiBao = int.Parse(Console.ReadLine());
        }

        public override void Xuat()
        {
            base.Xuat();
            Console.WriteLine($" | So bai bao: {SoBaiBao}");
        }

        // Không cần viết hàm TinhLuong vì dùng chung công thức với NhaQuanLy
    }
}