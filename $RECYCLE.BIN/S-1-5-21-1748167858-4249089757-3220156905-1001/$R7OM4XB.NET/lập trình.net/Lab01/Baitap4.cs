using System;
using System.Collections.Generic;

namespace Lab01
{
    public abstract class NhanSu
    {
        protected string hoTen;
        protected int namSinh;
        protected string bangCap;

        public string HoTen { get { return hoTen; } set { hoTen = value; } }
        public int NamSinh { get { return namSinh; } set { namSinh = value; } }
        public string BangCap { get { return bangCap; } set { bangCap = value; } }

        public NhanSu() { }
        public NhanSu(string ten, int ns, string bc)
        {
            hoTen = ten;
            namSinh = ns;
            bangCap = bc;
        }

        public abstract float TinhLuong();

        public virtual void Show()
        {
            Console.WriteLine("------------------------------------------");
            Console.WriteLine("Họ tên: {0}", HoTen);
            Console.WriteLine("Năm sinh: {0}", NamSinh);
            Console.WriteLine("Bằng cấp: {0}", BangCap);
        }
    }

    public class NhaKhoaHoc : NhanSu
    {
        private string chucVu;
        private int soBaiBao;
        private int soNgayCong;
        private float bacLuong;

        public string ChucVu { get { return chucVu; } set { chucVu = value; } }
        public int SoBaiBao { get { return soBaiBao; } set { soBaiBao = value; } }
        public int SoNgayCong { get { return soNgayCong; } set { soNgayCong = value; } }
        public float BacLuong { get { return bacLuong; } set { bacLuong = value; } }

        public NhaKhoaHoc() { }
        public NhaKhoaHoc(string ten, int ns, string bc, string cv, int sbb, int snc, float bl)
            : base(ten, ns, bc)
        {
            chucVu = cv;
            soBaiBao = sbb;
            soNgayCong = snc;
            bacLuong = bl;
        }

        public override float TinhLuong()
        {
            return SoNgayCong * BacLuong;
        }

        public override void Show()
        {
            base.Show();
            Console.WriteLine("Chức vụ: {0}", ChucVu);
            Console.WriteLine("Số bài báo: {0}", SoBaiBao);
            Console.WriteLine("Lương (Công thức): {0} * {1}", SoNgayCong, BacLuong);
        }
    }

    public class NhaQuanLy : NhanSu
    {
        private string chucVu;
        private int soNgayCong;
        private float bacLuong;

        public string ChucVu { get { return chucVu; } set { chucVu = value; } }
        public int SoNgayCong { get { return soNgayCong; } set { soNgayCong = value; } }
        public float BacLuong { get { return bacLuong; } set { bacLuong = value; } }

        public NhaQuanLy() { }
        public NhaQuanLy(string ten, int ns, string bc, string cv, int snc, float bl)
            : base(ten, ns, bc)
        {
            chucVu = cv;
            soNgayCong = snc;
            bacLuong = bl;
        }

        public override float TinhLuong()
        {
            return SoNgayCong * BacLuong;
        }

        public override void Show()
        {
            base.Show();
            Console.WriteLine("Chức vụ: {0}", ChucVu);
            Console.WriteLine("Lương (Công thức): {0} * {1}", SoNgayCong, BacLuong);
        }
    }

    public class NhanVienPTN : NhanSu
    {
        private float luongTrongThang;

        public float LuongTrongThang { get { return luongTrongThang; } set { luongTrongThang = value; } }

        public NhanVienPTN() { }
        public NhanVienPTN(string ten, int ns, string bc, float ltt)
            : base(ten, ns, bc)
        {
            luongTrongThang = ltt;
        }

        public override float TinhLuong()
        {
            return LuongTrongThang;
        }

        public override void Show()
        {
            base.Show();
            Console.WriteLine("Lương khoán trong tháng: {0}", LuongTrongThang);
        }
    }

    class Tester_Bai4
    {
        public static void Main()
        {
            Console.Write("Nhập số lượng nhân sự: ");
            int n = int.Parse(Console.ReadLine());
            List<NhanSu> DanhSach = new List<NhanSu>();

            for (int i = 0; i < n; i++)
            {
                Console.WriteLine("\n==== Nhap thong tin Nhan Su thu {0} ====", i + 1);
                Console.WriteLine("Chọn loại nhân sự: (1) Nhà Khoa Học, (2) Nhà Quản Lý, (3) NV Phòng Thí Nghiệm: ");
                string loai = Console.ReadLine();

                Console.Write("Họ tên: "); string ten = Console.ReadLine();
                Console.Write("Năm sinh: "); int ns = int.Parse(Console.ReadLine());
                Console.Write("Bằng cấp: "); string bc = Console.ReadLine();

                if (loai == "1")
                {
                    Console.Write("Chức vụ: "); string cv = Console.ReadLine();
                    Console.Write("Số bài báo: "); int sbb = int.Parse(Console.ReadLine());
                    Console.Write("Số ngày công: "); int snc = int.Parse(Console.ReadLine());
                    Console.Write("Bậc lương: "); float bl = float.Parse(Console.ReadLine());
                    DanhSach.Add(new NhaKhoaHoc(ten, ns, bc, cv, sbb, snc, bl));
                }
                else if (loai == "2")
                {
                    Console.Write("Chức vụ: "); string cv = Console.ReadLine();
                    Console.Write("Số ngày công: "); int snc = int.Parse(Console.ReadLine());
                    Console.Write("Bậc lương: "); float bl = float.Parse(Console.ReadLine());
                    DanhSach.Add(new NhaQuanLy(ten, ns, bc, cv, snc, bl));
                }
                else if (loai == "3")
                {
                    Console.Write("Luong khoán: "); float ltt = float.Parse(Console.ReadLine());
                    DanhSach.Add(new NhanVienPTN(ten, ns, bc, ltt));
                }
            }

            float tongLuongQL = 0, tongLuongKH = 0, tongLuongPTN = 0;

            foreach (NhanSu ns in DanhSach)
            {
                ns.Show();
                float luong = ns.TinhLuong();

                if (ns is NhaQuanLy)
                    tongLuongQL += luong;
                else if (ns is NhaKhoaHoc)
                    tongLuongKH += luong;
                else if (ns is NhanVienPTN)
                    tongLuongPTN += luong;
            }

            Console.WriteLine("Tổng lương Quản Lý: {0}", tongLuongQL);
            Console.WriteLine("Tổng lương Nhà Khoa Học: {0}", tongLuongKH);
            Console.WriteLine("Tổng lương NV Phòng Thí Nghiệm: {0}", tongLuongPTN);

            Console.ReadLine();
        }
    }
}
