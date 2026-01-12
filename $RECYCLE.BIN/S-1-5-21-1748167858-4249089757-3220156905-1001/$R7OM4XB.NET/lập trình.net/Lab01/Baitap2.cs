using System;

namespace Lab01
{
    class Student2
    {
        private int SID;
        private string TenSV;
        private string Khoa;
        private float DiemTB;

        public Student2()
        {
            SID = 1;
            TenSV = "Nguyen Van Nam";
            Khoa = "CNTT";
            DiemTB = 7;
        }

        public Student2(Student2 stu)
        {
            SID = stu.SID;
            TenSV = stu.TenSV;
            Khoa = stu.Khoa;
            DiemTB = stu.DiemTB;
        }

        public Student2(int id, string ten, string kh, float dtb)
        {
            SID = id;
            TenSV = ten;
            Khoa = kh;
            DiemTB = dtb;
        }

        public int GetSID() { return SID; }
        public void SetSID(int id) { SID = id; }

        public string GetTenSV() { return TenSV; }
        public void SetTenSV(string ten) { TenSV = ten; }

        public string GetKhoa() { return Khoa; }
        public void SetKhoa(string kh) { Khoa = kh; }

        public float GetDiemTB() { return DiemTB; }
        public void SetDiemTB(float dtb) { DiemTB = dtb; }

        public void Show()
        {
            Console.WriteLine("MSSV:{0}", SID);
            Console.WriteLine("Ten SV:{0}", TenSV);
            Console.WriteLine("Khoa:{0}", Khoa);
            Console.WriteLine("Diem TB:{0}", DiemTB);
        }
    }

    class Tester_Bai2
    {
        public static Student2 Nhap1SV()
        {
            Student2 sv = new Student2();

            Console.Write("Ma SV:");
            sv.SetSID(int.Parse(Console.ReadLine()));

            Console.Write("Ten:");
            sv.SetTenSV(Console.ReadLine());

            Console.Write("Khoa:");
            sv.SetKhoa(Console.ReadLine());

            Console.Write("Diem TB:");
            sv.SetDiemTB(float.Parse(Console.ReadLine()));

            return sv;
        }

        public static Student2[] NhapDS()
        {
            Console.Write("Nhap so luong SV:");
            int n = int.Parse(Console.ReadLine());

            Student2[] ds = new Student2[n];
            for (int i = 0; i < n; i++)
                ds[i] = Nhap1SV();

            return ds;
        }

        public static void XuatDS(Student2[] ds)
        {
            foreach (Student2 sv in ds)
                sv.Show();
        }
    }
}
