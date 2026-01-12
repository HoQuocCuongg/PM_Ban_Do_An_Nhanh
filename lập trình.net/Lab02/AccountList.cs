using System;
using System.Collections;
using System.IO;

namespace Lab02
{
    // ======================
    // CÂU 3 + 4: ACCOUNT LIST
    // ======================
    internal class AccountList
    {
        private ArrayList list = new ArrayList();

        // ---- CÂU 3 ----
        public void NewAccount()
        {
            Account acc = new Account();
            acc.Input();
            list.Add(acc);
        }

        public void Report()
        {
            Console.WriteLine("\n--- ACCOUNT LIST ---");
            foreach (Account acc in list)
                acc.Show();
        }

        public void SaveFile()
        {
            Console.Write("File name: ");
            string file = Console.ReadLine();

            using (StreamWriter sw = new StreamWriter(file))
            {
                foreach (Account acc in list)
                {
                    sw.WriteLine($"{acc.AccountID}|{acc.FirstName}|{acc.LastName}|{acc.Balance}");
                }
            }
        }

        public void LoadFile()
        {
            Console.Write("File name: ");
            string file = Console.ReadLine();

            list.Clear();

            using (StreamReader sr = new StreamReader(file))
            {
                string line;
                while ((line = sr.ReadLine()) != null)
                {
                    string[] p = line.Split('|');
                    Account acc = new Account(
                        p[0],
                        p[1],
                        p[2],
                        double.Parse(p[3])
                    );
                    list.Add(acc);
                }
            }
        }

        // ---- CÂU 4 ----
        public void Sort(IComparer comparer)
        {
            list.Sort(comparer);
        }

        public void RemoveByID(string id)
        {
            list.Sort(new SortByAccountID());
            int index = list.BinarySearch(
                new Account { AccountID = id },
                new SortByAccountID()
            );

            if (index >= 0)
                list.RemoveAt(index);
            else
                Console.WriteLine("Account not found!");
        }
    }
}
