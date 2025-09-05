package college;
import java.util.Scanner;

public class Book {
    int srno, bookQuantity, bookQtyCopy;
    String bookName, authorName;

    Scanner sc = new Scanner(System.in);

    // Constructor that takes input from user
    public Book() {
        System.out.print("Enter the serial number: ");
        this.srno = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter the Book name: ");
        this.bookName = sc.nextLine();

        System.out.print("Enter the Book Quantity: ");
        this.bookQuantity = sc.nextInt();

        System.out.print("Enter the Book Quantity Copy: ");
        this.bookQtyCopy = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter the Book Author name: ");
        this.authorName = sc.nextLine();
    }

    // Overloaded constructor (if we want to add book without scanner)
    public Book(int srno, String bookName, int bookQuantity, int bookQtyCopy, String authorName) {
        this.srno = srno;
        this.bookName = bookName;
        this.bookQuantity = bookQuantity;
        this.bookQtyCopy = bookQtyCopy;
        this.authorName = authorName;
    }

    // Show book details
    public void showBookInfo() {
        System.out.println("Serial No: " + srno);
        System.out.println("Book Name: " + bookName);
        System.out.println("Quantity: " + bookQuantity);
        System.out.println("Quantity Copy: " + bookQtyCopy);
        System.out.println("Author: " + authorName);
        System.out.println("-----------------------------");
    }
}
