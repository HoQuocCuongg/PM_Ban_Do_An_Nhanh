using System;
using System.Collections;
using System.Collections.Generic;

namespace Lab01
{
    class People
    {
        public string Name { get; set; }
        public string Faculty { get; set; }

        public People() { }
        public People(string name, string fac)
        {
            Name = name;
            Faculty = fac;
        }
    }

    class Student3 : People
    {
        private int SID;
        private float Mark;

        public Student3() { }

        public Student3(int id, string name, string fac, float mark)
            : base(name, fac)
        {
            SID = id;
            Mark = mark;
        }

        public int GetSID() { return SID; }
        public void SetSID(int id) { SID = id; }

        public float GetMark() { return Mark; }
        public void SetMark(float m) { Mark = m; }

        public void Show()
        {
            Console.WriteLine("MSSV:{0}", SID);
            Console.WriteLine("Ten SV:{0}", Name);
            Console.WriteLine("Khoa:{0}", Faculty);
            Console.WriteLine("Diem TB:{0}", Mark);
        }
    }

    class Tester_Bai3
    {
        public static Student3 Nhap1SV()
        {
            Student3 sv = new Student3();

            Console.Write("Ma SV:");
            sv.SetSID(int.Parse(Console.ReadLine()));

            Console.Write("Ten:");
            sv.Name = Console.ReadLine();

            Console.Write("Khoa:");
            sv.Faculty = Console.ReadLine();

            Console.Write("Diem TB:");
            sv.SetMark(float.Parse(Console.ReadLine()));

            return sv;
        }

        public static List<Student3> NhapDS_List()
        {
            Console.Write("Nhap so luong SV:");
            int n = int.Parse(Console.ReadLine());

            List<Student3> ds = new List<Student3>();
            for (int i = 0; i < n; i++)
                ds.Add(Nhap1SV());

            return ds;
        }

        public static ArrayList NhapDS_ArrayList()
        {
            Console.Write("Nhap so luong SV:");
            int n = int.Parse(Console.ReadLine());

            ArrayList ds = new ArrayList();
            for (int i = 0; i < n; i++)
                ds.Add(Nhap1SV());

            return ds;
        }

        public static void XuatDS(IEnumerable ds)
        {
            foreach (Student3 sv in ds)
                sv.Show();
        }
    }
}
