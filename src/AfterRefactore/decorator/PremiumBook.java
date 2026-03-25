public class PremiumBook extends BookDecorator {

    public PremiumBook(Book book) {
        super(book);
    }

    public int getBorrowDays() {
        return 7 + 10;
    }
}