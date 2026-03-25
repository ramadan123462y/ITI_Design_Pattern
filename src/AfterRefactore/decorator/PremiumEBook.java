public class PremiumEBook extends BookDecorator {

    public PremiumEBook(Book book) {
        super(book);
    }

    @Override
    public void borrowBook(User user) {
        if (user.isPremium()) {
            System.out.println("Premium access granted");
            book.borrowBook(user);
        } else {
            System.out.println("Upgrade to premium");
        }
    }
}