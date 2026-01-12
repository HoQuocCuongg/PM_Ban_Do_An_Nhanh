using System;

namespace Lab01
{
    class Student
    {
        private int SID;
        private string TenSV;
        private string Khoa;
        private float DiemTB;

        public Student()
        {
            SID = 1;
            TenSV = "Nguyen Van Nam";
            Khoa = "CNTT";
            DiemTB = 7;
        }

        public Student(Student stu)
        {
            SID = stu.SID;
            TenSV = stu.TenSV;
            Khoa = stu.Khoa;
            DiemTB = stu.DiemTB;
        }

        public Student(int id, string ten, string kh, float dtb)
        {
            SID = id;
            TenSV = ten;
            Khoa = kh;
            DiemTB = dtb;
        }

        public int StudentID { get { return SID; } set { SID = value; } }
        public string Name { get { return TenSV; } set { TenSV = value; } }
        public string Faculty { get { return Khoa; } set { Khoa = value; } }
        public float Mark { get { return DiemTB; } set { DiemTB = value; } }

        public void Show()
        {
            Console.WriteLine("MSSV:{0}", SID);
            Console.WriteLine("Ten SV:{0}", TenSV);
            Console.WriteLine("Khoa:{0}", Khoa);
            Console.WriteLine("Diem TB:{0}", DiemTB);
        }
    }
}
