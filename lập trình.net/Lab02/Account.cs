using System;

namespace Lab02
{
    // ======================
    // CÂU 3: ACCOUNT CLASS
    // ======================
    internal class Account
    {
        public string AccountID { get; set; }
        public string FirstName { get; set; }
        public string LastName { get; set; }
        public double Balance { get; set; }

        public Account() { }

        public Account(string id, string fn, string ln, double bal)
        {
            AccountID = id;
            FirstName = fn;
            LastName = ln;
            Balance = bal;
        }

        public void Input()
        {
            Console.Write("Account ID: ");
            AccountID = Console.ReadLine();

            Console.Write("First Name: ");
            FirstName = Console.ReadLine();

            Console.Write("Last Name: ");
            LastName = Console.ReadLine();

            Console.Write("Balance: ");
            Balance = double.Parse(Console.ReadLine());
        }

        public void Show()
        {
            Console.WriteLine($"{AccountID} | {FirstName} {LastName} | {Balance}");
        }
    }
}
