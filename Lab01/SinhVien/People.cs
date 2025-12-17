using System;

namespace ConsoleApp1
{
    public class People
    {
        protected string HoTen;

        public void SetHoTen(string ten)
        {
            HoTen = ten;
        }

        public string GetHoTen()
        {
            return HoTen;
        }
    }
}