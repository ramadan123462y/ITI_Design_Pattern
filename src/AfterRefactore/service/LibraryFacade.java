public class LibraryFacade {

    private LibraryService library = LibraryService.getInstance();

    public void borrow(String title, User user) {
        library.borrowBook(title, user);
    }

    public void returnBook(String title) {
        library.returnBook(title);
    }
}