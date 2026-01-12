using System;
using System.Collections.Generic;
using System.Text;

namespace ConsoleApp1
{
    class Program
    {
        static void Main(string[] args)
        {
            Console.OutputEncoding = Encoding.UTF8;
            List<NhanVien> dsNhanVien = new List<NhanVien>();
            int chon;

            do
            {
                Console.Clear();
                Console.WriteLine("=== QUAN LY NHAN SU VIEN KHOA HOC ===");
                Console.WriteLine("1. Nhap Nha Khoa Hoc");
                Console.WriteLine("2. Nhap Nha Quan Ly");
                Console.WriteLine("3. Nhap NV Phong Thi Nghiem");
                Console.WriteLine("4. Xuat danh sach & Tong luong");
                Console.WriteLine("0. Thoat");
                Console.Write("Moi ban chon: ");

                if (!int.TryParse(Console.ReadLine(), out chon)) chon = -1;

                switch (chon)
                {
                    case 1:
                        Console.WriteLine("\n--- Nhap thong tin Nha Khoa Hoc ---");
                        NhaKhoaHoc nkh = new NhaKhoaHoc();
                        nkh.Nhap();
                        dsNhanVien.Add(nkh);
                        break;

                    case 2:
                        Console.WriteLine("\n--- Nhap thong tin Nha Quan Ly ---");
                        NhaQuanLy nql = new NhaQuanLy();
                        nql.Nhap();
                        dsNhanVien.Add(nql);
                        break;

                    case 3:
                        Console.WriteLine("\n--- Nhap thong tin NV Phong Thi Nghiem ---");
                        NVPhongThiNghiem ptn = new NVPhongThiNghiem();
                        ptn.Nhap();
                        dsNhanVien.Add(ptn);
                        break;

                    case 4:
                        Console.WriteLine("\n======= DANH SACH NHAN VIEN =======");
                        double tongLuong = 0;
                        foreach (NhanVien nv in dsNhanVien)
                        {
                            // Xuất thông tin
                            nv.Xuat();
                            // In thêm lương thực lãnh
                            Console.WriteLine($" => Tong Luong: {nv.TinhLuong()}");

                            tongLuong += nv.TinhLuong();
                        }
                        Console.WriteLine("===================================");
                        Console.WriteLine($"TONG LUONG PHAI TRA TOAN VIEN: {tongLuong}");
                        Console.ReadKey();
                        break;

                    case 0:
                        Console.WriteLine("Ket thuc chuong trinh.");
                        break;

                    default:
                        Console.WriteLine("Chon sai, vui long chon lai!");
                        Console.ReadKey();
                        break;
                }

            } while (chon != 0);
        }
    }
}