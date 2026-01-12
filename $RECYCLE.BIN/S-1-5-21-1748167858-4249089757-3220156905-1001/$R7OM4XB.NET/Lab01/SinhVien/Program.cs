using System;
using System.Collections.Generic;
using System.Collections;
using System.Text;

namespace ConsoleApp1
{
    class Tester
    {
        public static Student Nhap1SV()
        {
            Student sv = new Student();
            Console.Write(" - Nhap MaSV: ");
            sv.SetStudentID(int.Parse(Console.ReadLine()));
            Console.Write(" - Ho ten SV: ");
            sv.SetHoTen(Console.ReadLine());
            Console.Write(" - Nhap khoa: ");
            sv.SetFaculty(Console.ReadLine());
            Console.Write(" - Nhap Diem TB: ");
            sv.SetMark(float.Parse(Console.ReadLine()));
            return sv;
        }

        public static void NhapDS(List<Student> list, int n)
        {
            for (int i = 0; i < n; i++)
            {
                Console.WriteLine($"Nhap SV thu {i + 1}:");
                list.Add(Nhap1SV());
            }
        }

        public static void XuatDS(List<Student> list)
        {
            foreach (Student sv in list) sv.Show();
        }

        public static void Main()
        {
            Console.OutputEncoding = Encoding.UTF8;
            List<Student> listSV = new List<Student>();

            Console.Write("Nhap so luong SV: ");
            int n = int.Parse(Console.ReadLine());

            NhapDS(listSV, n);
            XuatDS(listSV);

            Console.ReadLine();
        }
    }
}