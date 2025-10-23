import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Book> borrowedBooks = new ArrayList<>(); 
    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getTitle() + " added to library.");
    }
    public void showAllBooks() {
        System.out.println("Library Books:");
        for (Book b : books) {
            b.displayBookInfo();
        }
    }
    public void borrowBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.borrowBook();
                if (!borrowedBooks.contains(b)) {
                    borrowedBooks.add(b); 
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }
    public void returnBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.returnBook();
                borrowedBooks.remove(b);
                return;
            }
        }
        System.out.println("Book not found!");
    }
    public void showBorrowedBooks(User user) {
        System.out.println("\nBooks borrowed by " + user.getName() + ":");
        if (borrowedBooks.isEmpty()) {
            System.out.println("No books borrowed yet.");
        } else {
            for (Book b : borrowedBooks) {
                System.out.println("- " + b.getTitle());
            }
        }
    }
    public static void main(String[] args) {
        Library library = new Library();
        library.addBook(new Book("The Alchemist", "Paulo Coelho"));
        library.addBook(new Book("Think Like a Monk", "Jay Shetty"));
        library.addBook(new Book("Atomic Habits", "James Clear"));
        library.addBook(new Book("Girl, Stop Apologizing", "Rachel Hollis"));
        library.addBook(new Book("You Are a Badass", "Jen Sincero"));
        library.addBook(new Book("The Years of Yes", "Shonda Rhimes"));
        library.addBook(new Book("Big Magic", "Elizabeth Gilbert"));
        User user = new User("Chandana", 101);
        user.displayUserInfo();
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("1. Show all books");
            System.out.println("2. Borrow a book");
            System.out.println("3. Return a book");
            System.out.println("4. Show borrowed books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    library.showAllBooks();
                    break;
                case 2:
                    System.out.print("Enter book title to borrow: ");
                    String borrowTitle = sc.nextLine();
                    library.borrowBook(borrowTitle);
                    break;
                case 3:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    library.returnBook(returnTitle);
                    break;
                case 4:
                    library.showBorrowedBooks(user);
                    break;
                case 5:
                    System.out.println("Exiting system... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
