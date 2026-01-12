using System;
using System.Text;

namespace Lab02
{
    internal class Program
    {
        static void Main()
        {
            Console.OutputEncoding = Encoding.UTF8;

            while (true)
            {
                Console.WriteLine("\n========= LAB 02 =========");
                Console.WriteLine("1. Câu 1 + 2: Book Managing");
                Console.WriteLine("2. Câu 3 + 4: Account Managing");
                Console.WriteLine("0. Exit");
                Console.Write("Choose: ");

                string choice = Console.ReadLine();

                switch (choice)
                {
                    case "1":
                        RunBook();
                        break;
                    case "2":
                        RunAccount();
                        break;
                    case "0":
                        return;
                    default:
                        Console.WriteLine("Invalid choice!");
                        break;
                }
            }
        }

        // ======================
        // CÂU 1 + 2: BOOK
        // ======================
        static void RunBook()
        {
            BookList bl = new BookList();

            Console.Write("Enter number of books: ");
            int n = int.Parse(Console.ReadLine());

            for (int i = 0; i < n; i++)
            {
                Console.WriteLine($"\nBook {i + 1}");
                Book b = new Book();
                b.Input();
                bl.Add(b);
            }

            Console.WriteLine("\n--- ALL BOOKS ---");
            bl.ShowAll();

            Console.WriteLine("\n--- SORT BY TITLE ---");
            bl.Sort();
            bl.ShowAll();

            Console.WriteLine("\n--- SORT BY AUTHOR ---");
            bl.Sort(new SortByAuthor());
            bl.ShowAll();

            Console.WriteLine("\n--- SORT BY YEAR ---");
            bl.Sort(new SortByYear());
            bl.ShowAll();

            Console.WriteLine("\n--- SORT BY PUBLISHER ---");
            bl.Sort(new SortByPublisher());
            bl.ShowAll();
        }

        // ======================
        // CÂU 3 + 4: ACCOUNT
        // ======================
        static void RunAccount()
        {
            AccountList al = new AccountList();
            string cmd;

            do
            {
                Console.WriteLine("\nAdd | Save | Load | Report | Remove | Exit");
                Console.Write("Command: ");
                cmd = Console.ReadLine();

                switch (cmd.ToLower())
                {
                    case "add":
                        al.NewAccount();
                        break;

                    case "save":
                        al.SaveFile();
                        break;

                    case "load":
                        al.LoadFile();
                        break;

                    case "report":
                        al.Report();
                        break;

                    case "remove":
                        Console.Write("Account ID: ");
                        al.RemoveByID(Console.ReadLine());
                        break;
                }

            } while (cmd.ToLower() != "exit");
        }
    }
}
