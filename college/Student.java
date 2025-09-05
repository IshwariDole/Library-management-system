package college;

import java.util.Scanner;

public class Student {
    String studentName;
    String regNum;
    Book borrowedBooks[] = new Book[3]; // Max 3 books per student
    public int booksCount = 0;

    Scanner input = new Scanner(System.in);

    // Constructor
    public Student() {
        System.out.print("Enter Student Name: ");
        this.studentName = input.nextLine();

        System.out.print("Enter Registration Number: ");
        this.regNum = input.nextLine();
    }

    // Show student info
    public void showInfo() {
        System.out.println("Name: " + studentName + " | Reg No: " + regNum + " | Books Borrowed: " + booksCount);
    }

    // Borrow a book
    public boolean borrowBook(Book b) {
        if (booksCount < 3) {
            borrowedBooks[booksCount] = b;
            booksCount++;
            return true;
        } else {
            System.out.println(studentName + " already borrowed maximum number of books!");
            return false;
        }
    }

    // Return a book
    public boolean returnBook(Book b) {
        for (int i = 0; i < booksCount; i++) {
            if (borrowedBooks[i] != null && borrowedBooks[i].equals(b)) {
                for (int j = i; j < booksCount - 1; j++) {
                    borrowedBooks[j] = borrowedBooks[j + 1];
                }
                borrowedBooks[booksCount - 1] = null;
                booksCount--;
                return true;
            }
        }
        return false;
    }
}
