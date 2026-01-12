using System.Collections;

namespace Lab02
{
    // ======================
    // CÂU 4: ACCOUNT SORTERS
    // ======================

    internal class SortByAccountID : IComparer
    {
        public int Compare(object x, object y)
        {
            return ((Account)x).AccountID.CompareTo(((Account)y).AccountID);
        }
    }

    internal class SortByBalance : IComparer
    {
        public int Compare(object x, object y)
        {
            return ((Account)x).Balance.CompareTo(((Account)y).Balance);
        }
    }

    internal class SortByFirstName : IComparer
    {
        public int Compare(object x, object y)
        {
            return ((Account)x).FirstName.CompareTo(((Account)y).FirstName);
        }
    }
}
