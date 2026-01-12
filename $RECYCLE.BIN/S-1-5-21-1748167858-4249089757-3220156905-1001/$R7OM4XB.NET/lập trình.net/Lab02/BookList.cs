using System.Collections;

namespace Lab02
{
    // ======================
    // CÂU 1: BOOK LIST
    // ======================
    internal class BookList
    {
        private ArrayList list = new ArrayList();

        public void Add(Book b)
        {
            list.Add(b);
        }

        public void ShowAll()
        {
            foreach (Book b in list)
            {
                b.Show();
                System.Console.WriteLine(new string('-', 40));
            }
        }

        public void Sort()
        {
            list.Sort(); // IComparable → Title
        }

        public void Sort(IComparer comparer)
        {
            list.Sort(comparer);
        }
    }
}
