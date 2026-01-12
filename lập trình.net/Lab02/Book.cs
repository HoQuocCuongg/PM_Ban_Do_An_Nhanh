using System;
using System.Collections;

namespace Lab02
{
    // ======================
    // CÂU 1: BOOK CLASS
    // ======================
    internal class Book : IComparable
    {
        private string title;
        private string author;
        private string publisher;
        private int year;
        private string isbn;
        private ArrayList chapters = new ArrayList();

        public string Title
        {
            get { return title; }
            set { title = value; }
        }

        public string Author
        {
            get { return author; }
            set { author = value; }
        }

        public string Publisher
        {
            get { return publisher; }
            set { publisher = value; }
        }

        public int Year
        {
            get { return year; }
            set { year = value; }
        }

        public string ISBN
        {
            get { return isbn; }
            set { isbn = value; }
        }

        public string this[int index]
        {
            get { return chapters[index].ToString(); }
            set
            {
                if (index == chapters.Count)
                    chapters.Add(value);
                else
                    chapters[index] = value;
            }
        }

        public void Input()
        {
            Console.Write("Title: ");
            Title = Console.ReadLine();

            Console.Write("Author: ");
            Author = Console.ReadLine();

            Console.Write("Publisher: ");
            Publisher = Console.ReadLine();

            Console.Write("Year: ");
            Year = int.Parse(Console.ReadLine());

            Console.Write("ISBN: ");
            ISBN = Console.ReadLine();

            Console.Write("Number of chapters: ");
            int n = int.Parse(Console.ReadLine());

            for (int i = 0; i < n; i++)
            {
                Console.Write($"Chapter {i + 1}: ");
                this[i] = Console.ReadLine();
            }
        }

        public void Show()
        {
            Console.WriteLine($"{Title} | {Author} | {Publisher} | {Year} | {ISBN}");
            Console.WriteLine("Chapters:");
            foreach (string c in chapters)
                Console.WriteLine("- " + c);
        }

        // CÂU 2 – sort mặc định theo Title
        public int CompareTo(object obj)
        {
            return this.Title.CompareTo(((Book)obj).Title);
        }
    }
}
