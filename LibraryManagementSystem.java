import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    void display() {
        System.out.println("Book ID : " + id);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.println("Status  : " + (isIssued ? "Issued" : "Available"));
        System.out.println("----------------------------------");
    }
}

public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Exit");
            System.out.print("Enter your choice : ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: addBook(); break;
                case 2: displayBooks(); break;
                case 3: searchBook(); break;
                case 4: issueBook(); break;
                case 5: returnBook(); break;
                case 6: deleteBook(); break;
                case 7: System.out.println("Exiting... Thank you!"); break;
                default: System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);
    }

    static void addBook() {
        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title : ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name : ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book Added Successfully!");
    }

    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }
        System.out.println("\n----- BOOK LIST -----");
        for (Book b : books) b.display();
    }

    static void searchBook() {
        System.out.print("Enter Book ID to Search : ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                System.out.println("Book Found:");
                b.display();
                return;
            }
        }
        System.out.println("Book Not Found!");
    }

    static void issueBook() {
        System.out.print("Enter Book ID to Issue : ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                if (b.isIssued) {
                    System.out.println("Book is already issued!");
                } else {
                    b.isIssued = true;
                    System.out.println("Book Issued Successfully!");
                }
                return;
            }
        }
        System.out.println("Book Not Found!");
    }

    static void returnBook() {
        System.out.print("Enter Book ID to Return : ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                if (!b.isIssued) {
                    System.out.println("This book was not issued!");
                } else {
                    b.isIssued = false;
                    System.out.println("Book Returned Successfully!");
                }
                return;
            }
        }
        System.out.println("Book Not Found!");
    }

    static void deleteBook() {
        System.out.print("Enter Book ID to Delete : ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                books.remove(b);
                System.out.println("Book Deleted Successfully!");
                return;
            }
        }
        System.out.println("Book Not Found!");
    }
}
