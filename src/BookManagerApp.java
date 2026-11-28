import java.util.ArrayList;
import java.util.Scanner;

public class BookManagerApp {
    private static final ArrayList<Book> books = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> createBook();
                case 2 -> viewBooks();
                case 3 -> updateBook();
                case 4 -> deleteBook();
                case 5 -> {
                    running = false;
                    System.out.println("Exiting Book Manager. Goodbye!");
                }
                default -> System.out.println("Invalid option. Choose between 1 and 5.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Book Inventory CRUD Menu ===");
        System.out.println("1. Add Book (Create)");
        System.out.println("2. View All Books (Read)");
        System.out.println("3. Update Book by ID (Update)");
        System.out.println("4. Delete Book by ID (Delete)");
        System.out.println("5. Exit");
    }

    private static void createBook() {
        int id = readInt("Enter Book ID: ");
        if (findBookById(id) != null) {
            System.out.println("A book with ID " + id + " already exists.");
            return;
        }
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        double price = readDouble("Enter Price: ");

        books.add(new Book(id, title, author, price));
        System.out.println("Book added successfully.");
    }

    private static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the list.");
            return;
        }
        System.out.println("\n--- Books List ---");
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void updateBook() {
        int id = readInt("Enter Book ID to update: ");
        Book book = findBookById(id);
        if (book == null) {
            System.out.println("Book with ID " + id + " not found.");
            return;
        }
        System.out.print("Enter new Title: ");
        book.setTitle(scanner.nextLine().trim());
        System.out.print("Enter new Author: ");
        book.setAuthor(scanner.nextLine().trim());
        book.setPrice(readDouble("Enter new Price: "));
        System.out.println("Book updated successfully.");
    }

    private static void deleteBook() {
        int id = readInt("Enter Book ID to delete: ");
        Book book = findBookById(id);
        if (book == null) {
            System.out.println("Book with ID " + id + " not found.");
            return;
        }
        books.remove(book);
        System.out.println("Book deleted successfully.");
    }

    private static Book findBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}