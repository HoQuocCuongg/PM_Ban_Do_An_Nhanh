namespace Lab02
{
    // ======================
    // CÂU 1: IBOOK INTERFACE
    // ======================
    internal interface IBook
    {
        string Title { get; set; }
        string Author { get; set; }
        string Publisher { get; set; }
        int Year { get; set; }
        string ISBN { get; set; }

        // Indexer cho chương sách
        string this[int index] { get; set; }

        void Show();
    }
}
