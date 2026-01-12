using System;

namespace ConsoleApp1
{
    public class Student : People
    {
        private int SID;
        private string Khoa;
        private float DiemTB;

        public void SetStudentID(int id) { SID = id; }
        public int GetStudentID() { return SID; }

        public void SetFaculty(string faculty) { Khoa = faculty; }
        public string GetFaculty() { return Khoa; }

        public void SetMark(float mark) { DiemTB = mark; }
        public float GetMark() { return DiemTB; }

        public void Show()
        {
            Console.WriteLine("MSSV: {0} | Ten: {1} | Khoa: {2} | Diem: {3}",
                              SID, this.GetHoTen(), Khoa, DiemTB);
        }
    }
}