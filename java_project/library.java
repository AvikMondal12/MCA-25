import java.util.HashSet;
import java.util.Objects;
import java.util.Scanner;

// Book class
class Book {
    private String isbn;
    private String title;
    private String author;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book book = (Book) obj;
        return isbn.equals(book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return "ISBN: " + isbn + ", Title: " + title + ", Author: " + author;
    }
}

// Main Application
public class library {
    public static void main(String[] args) {

        HashSet<Book> library = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book by ISBN");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    Book newBook = new Book(isbn, title, author);

                    if (library.add(newBook)) {
                        System.out.println("Book added successfully!");
                    } else {
                        System.out.println("Duplicate book! ISBN already exists.");
                    }
                    break;

                case 2:
                    if (library.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        System.out.println("\nLibrary Books:");
                        for (Book b : library) {
                            System.out.println(b);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter ISBN to search: ");
                    String searchIsbn = sc.nextLine();

                    boolean found = false;
                    for (Book b : library) {
                        if (b.getIsbn().equals(searchIsbn)) {
                            System.out.println("Book Found: " + b);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter ISBN to remove: ");
                    String removeIsbn = sc.nextLine();

                    Book toRemove = null;
                    for (Book b : library) {
                        if (b.getIsbn().equals(removeIsbn)) {
                            toRemove = b;
                            break;
                        }
                    }

                    if (toRemove != null) {
                        library.remove(toRemove);
                        System.out.println("Book removed successfully.");
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}