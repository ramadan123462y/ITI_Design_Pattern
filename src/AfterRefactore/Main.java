public class Main {

    public static void main(String[] args) {

        LibraryService library = LibraryService.getInstance();

        Book book = BookFactory.createBook("EBOOK", "Design Patterns");

        User user = new User("ramadan", true);

        book.addObserver(user);

        library.addBook(book);

        LibraryFacade facade = new LibraryFacade();

        facade.borrow("Design Patterns", user);
        facade.returnBook("Design Patterns");

        // Approval system
        Approver librarian = new Librarian();
        Approver manager = new Manager();
        Approver director = new Director();

        librarian.setNext(manager);
        manager.setNext(director);

        librarian.approve(15);
    }
}