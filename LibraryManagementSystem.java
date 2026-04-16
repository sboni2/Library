import java.util.*;

class Book {
    int id;
    String title;
    String author;
    int quantity;

    Book(int id, String title, String author, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }
}

class User {
    int id;
    String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Transaction {
    int userId;
    int bookId;
    int issueDay;
    int returnDay;
    boolean returned;

    Transaction(int userId, int bookId, int issueDay) {
        this.userId = userId;
        this.bookId = bookId;
        this.issueDay = issueDay;
        this.returned = false;
    }
}

public class LibraryManagementSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Transaction> transactions = new ArrayList<>();

    static int currentDay = 0;
    static final int MAX_DAYS = 7;
    static final int FINE_PER_DAY = 5;

    public static void main(String[] args) {

        // Sample login
        System.out.println("Enter Username:");
        String username = sc.next();
        System.out.println("Enter Password:");
        String password = sc.next();

        if (!username.equals("admin") || !password.equals("1234")) {
            System.out.println("Invalid Login!");
            return;
        }

        int choice;
        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add User");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. View Transactions");
            System.out.println("7. Next Day");
            System.out.println("0. Exit");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addBook(); break;
                case 2: viewBooks(); break;
                case 3: addUser(); break;
                case 4: issueBook(); break;
                case 5: returnBook(); break;
                case 6: viewTransactions(); break;
                case 7: currentDay++; System.out.println("Day advanced to: " + currentDay); break;
                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }

    static void addBook() {
        System.out.println("Enter Book ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Title:");
        String title = sc.nextLine();

        System.out.println("Enter Author:");
        String author = sc.nextLine();

        System.out.println("Enter Quantity:");
        int qty = sc.nextInt();

        books.add(new Book(id, title, author, qty));
        System.out.println("Book added successfully!");
    }

    static void viewBooks() {
        for (Book b : books) {
            System.out.println(b.id + " | " + b.title + " | " + b.author + " | Qty: " + b.quantity);
        }
    }

    static void addUser() {
        System.out.println("Enter User ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Name:");
        String name = sc.nextLine();

        users.add(new User(id, name));
        System.out.println("User added successfully!");
    }

    static void issueBook() {
        System.out.println("Enter User ID:");
        int userId = sc.nextInt();

        System.out.println("Enter Book ID:");
        int bookId = sc.nextInt();

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (book.quantity <= 0) {
            System.out.println("Book not available!");
            return;
        }

        book.quantity--;
        transactions.add(new Transaction(userId, bookId, currentDay));

        System.out.println("Book issued successfully!");
    }

    static void returnBook() {
        System.out.println("Enter User ID:");
        int userId = sc.nextInt();

        System.out.println("Enter Book ID:");
        int bookId = sc.nextInt();

        for (Transaction t : transactions) {
            if (t.userId == userId && t.bookId == bookId && !t.returned) {
                t.returned = true;
                t.returnDay = currentDay;

                Book book = findBook(bookId);
                book.quantity++;

                int days = t.returnDay - t.issueDay;

                if (days > MAX_DAYS) {
                    int fine = (days - MAX_DAYS) * FINE_PER_DAY;
                    System.out.println("Late return! Fine: ₹" + fine);
                } else {
                    System.out.println("Returned on time!");
                }

                return;
            }
        }

        System.out.println("Transaction not found!");
    }

    static void viewTransactions() {
        for (Transaction t : transactions) {
            System.out.println("User: " + t.userId +
                    " Book: " + t.bookId +
                    " Issued: " + t.issueDay +
                    " Returned: " + (t.returned ? t.returnDay : "Not yet"));
        }
    }

    static Book findBook(int id) {
        for (Book b : books) {
            if (b.id == id) return b;
        }
        return null;
    }
}
