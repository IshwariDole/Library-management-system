package college;

import java.util.Scanner;

public class Books {
    Book bk[] = new Book[50];  // Array of books
    public int count = 0;
    Scanner sc = new Scanner(System.in);

    // Compare 2 books for duplicate
    public int compareBookObject(Book b1, Book b2) {
        if (b1.bookName.equalsIgnoreCase(b2.bookName)) {
            System.out.println("Book with this name already exists!");
            return 0;
        }
        if (b1.srno == b2.srno) {
            System.out.println("Book with this serial already exists!");
            return 0;
        }
        return 1;
    }

    // Add new book
    public void addBook(Book b) {
        for (int i = 0; i < count; i++) {
            if (this.compareBookObject(b, this.bk[i]) == 0) {
                return; // duplicate found
            }
        }
        if (count < 50) {
            bk[count] = b;
            count++;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("No space to add more books!!");
        }
    }

    // Search by Serial Number
    public void searchBySno() {
        System.out.println("\n\tSearch By Serial Number");
        System.out.print("Enter serial number of book: ");
        int srno = sc.nextInt();

        boolean found = false;
        System.out.println("S.No\tName\tAuthor\tAvailable Qty\tTotal Qty");

        for (int i = 0; i < count; i++) {
            if (srno == bk[i].srno) {
                System.out.println(
                    bk[i].srno + "\t"
                    + bk[i].bookName + "\t"
                    + bk[i].authorName + "\t"
                    + bk[i].bookQtyCopy + "\t"
                    + bk[i].bookQuantity);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No book with Serial No " + srno + " found.");
        }
    }

    // Search by Author
    public void searchByAuthorName() {
        System.out.println("\n\tSearch By Author's Name");
        sc.nextLine(); // clear buffer
        System.out.print("Enter Author Name: ");
        String authorName = sc.nextLine();

        boolean found = false;
        System.out.println("S.No\tName\tAuthor\tAvailable Qty\tTotal Qty");

        for (int i = 0; i < count; i++) {
            if (authorName.equalsIgnoreCase(bk[i].authorName)) {
                System.out.println(
                    bk[i].srno + "\t"
                    + bk[i].bookName + "\t"
                    + bk[i].authorName + "\t"
                    + bk[i].bookQtyCopy + "\t"
                    + bk[i].bookQuantity);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books by " + authorName + " found.");
        }
    }

    // Show all books
    public void showAllBooks() {
        System.out.println("\n\tShowing All Books");
        System.out.println("S.No\tName\tAuthor\tAvailable Qty\tTotal Qty");
        for (int i = 0; i < count; i++) {
            System.out.println(
                bk[i].srno + "\t"
                + bk[i].bookName + "\t"
                + bk[i].authorName + "\t"
                + bk[i].bookQtyCopy + "\t"
                + bk[i].bookQuantity);
        }
    }

    // Upgrade book quantity
    public void upgradeBookQty() {
        System.out.println("\n\tUpgrade Quantity of a Book");
        System.out.print("Enter Serial No of Book: ");
        int sNo = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (sNo == bk[i].srno) {
                System.out.print("Enter No of Books to Add: ");
                int addingQty = sc.nextInt();
                bk[i].bookQuantity += addingQty;
                bk[i].bookQtyCopy += addingQty;
                System.out.println("Book quantity updated!");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Menu
    public void dispMenu() {
        System.out.println("-------------------------------------------------");
        System.out.println("Press 1 to Add new Book.");
        System.out.println("Press 2 to Upgrade Quantity of a Book.");
        System.out.println("Press 3 to Search a Book by Serial No.");
        System.out.println("Press 4 to Search a Book by Author.");
        System.out.println("Press 5 to Show All Books.");
        System.out.println("Press 6 to Register Student.");
        System.out.println("Press 7 to Show All Registered Students.");
        System.out.println("Press 8 to Check Out Book.");
        System.out.println("Press 9 to Check In Book.");
        System.out.println("Press 0 to Exit Application.");
        System.out.println("-------------------------------------------------");
    }

    // Check if book is available
    public int isAvailable(int sNo) {
        for (int i = 0; i < count; i++) {
            if (sNo == bk[i].srno) {
                if (bk[i].bookQtyCopy > 0) {
                    System.out.println("Book is Available.");
                    return i;
                }
                System.out.println("Book is Unavailable.");
                return -1;
            }
        }
        System.out.println("No book with Serial Number " + sNo + " in library.");
        return -1;
    }

    // Checkout Book
    public Book checkOutBook() {
        System.out.print("Enter Serial No of Book to be Checked Out: ");
        int sNo = sc.nextInt();

        int bookIndex = isAvailable(sNo);
        if (bookIndex != -1) {
            bk[bookIndex].bookQtyCopy--;
            return bk[bookIndex];
        }
        return null;
    }

    // Checkin Book
    public void checkInBook(Book b) {
        for (int i = 0; i < count; i++) {
            if (b.equals(bk[i])) {
                bk[i].bookQtyCopy++;
                return;
            }
        }
    }
}
