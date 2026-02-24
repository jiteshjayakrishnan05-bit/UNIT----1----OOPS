
import java.util.Scanner;

class Book {
    int id;
    String title;
    String author;
    String publisher;
    double price;
    boolean issued;

    Book(int id, String title, String author, String publisher, double price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.issued = false;
    }

    void display() {
        System.out.println(id + "  " +title + "  " +author + "  " +publisher + "  " +price + "  Issued: " + issued);
    }
}


public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();

        // Array of Book objects
        Book[] books = new Book[n];

        // Input book details using for loop
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Book " + (i + 1));

            System.out.print("Book ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.print("Book Title: ");
            String title = sc.nextLine();

            System.out.print("Author Name: ");
            String author = sc.nextLine();

            System.out.print("Publisher: ");
            String publisher = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();

            books[i] = new Book(id, title, author, publisher, price);
        }

        // Display all books
        System.out.println("\nLibrary Books:");
        for (int i = 0; i < n; i++) {
            books[i].display();
        }

        sc.close();
    }
}
