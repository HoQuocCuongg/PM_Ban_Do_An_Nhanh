using System.Collections;

namespace Lab02
{
    // ======================
    // CÂU 2: BOOK SORTERS
    // ======================

    internal class SortByAuthor : IComparer
    {
        public int Compare(object x, object y)
        {
            return ((Book)x).Author.CompareTo(((Book)y).Author);
        }
    }

    internal class SortByYear : IComparer
    {
        public int Compare(object x, object y)
        {
            return ((Book)x).Year.CompareTo(((Book)y).Year);
        }
    }

    internal class SortByPublisher : IComparer
    {
        public int Compare(object x, object y)
        {
            return ((Book)x).Publisher.CompareTo(((Book)y).Publisher);
        }
    }
}
