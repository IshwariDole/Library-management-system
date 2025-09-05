package college;

import java.util.Scanner;

public class Students {
    Scanner input = new Scanner(System.in);
    Student theStudents[] = new Student[50];
    public static int count = 0;

    // Add student
    public void addStudent(Student s) {
        for (int i = 0; i < count; i++) {
            if (s.regNum.equalsIgnoreCase(theStudents[i].regNum)) {
                System.out.println("Student with Reg No " + s.regNum + " is already registered.");
                return;
            }
        }
        if (count < 50) {
            theStudents[count] = s;
            count++;
            System.out.println("Student registered successfully!");
        } else {
            System.out.println("No space to register more students.");
        }
    }

    // Show all students
    public void showAllStudents() {
        System.out.println("Student Name\t\tReg Number");
        for (int i = 0; i < count; i++) {
            System.out.println(theStudents[i].studentName + "\t\t" + theStudents[i].regNum);
        }
    }

    // Validate student
    public int isStudent() {
        input.nextLine(); // clear buffer
        System.out.print("Enter Reg Number: ");
        String regNum = input.nextLine();

        for (int i = 0; i < count; i++) {
            if (theStudents[i].regNum.equalsIgnoreCase(regNum)) {
                return i;
            }
        }
        System.out.println("Student not registered. Please register first.");
        return -1;
    }

    // Checkout a book
    public void checkOutBook(Books ob) {
        int studentIndex = this.isStudent();

        if (studentIndex != -1) {
            ob.showAllBooks();
            Book b = ob.checkOutBook();

            if (b != null) {
                Student s = theStudents[studentIndex];
                if (s.booksCount < 3) {
                    s.borrowBook(b);
                    System.out.println("Book successfully issued to " + s.studentName);
                } else {
                    System.out.println("Student cannot borrow more than 3 books.");
                }
            } else {
                System.out.println("Book not available.");
            }
        }
    }

    // Return a book
    public void checkInBook(Books ob) {
        int studentIndex = this.isStudent();
        if (studentIndex != -1) {
            Student s = theStudents[studentIndex];

            if (s.booksCount == 0) {
                System.out.println("This student has no borrowed books.");
                return;
            }

            System.out.println("S.No\t\tBook Name\t\tAuthor Name");
            for (int i = 0; i < s.booksCount; i++) {
                System.out.println(s.borrowedBooks[i].srno + "\t\t" 
                    + s.borrowedBooks[i].bookName + "\t\t" 
                    + s.borrowedBooks[i].authorName);
            }

            System.out.print("Enter Serial Number of Book to be Checked In: ");
            int sNo = input.nextInt();

            for (int i = 0; i < s.booksCount; i++) {
                if (s.borrowedBooks[i] != null && sNo == s.borrowedBooks[i].srno) {
                    ob.checkInBook(s.borrowedBooks[i]);
                    s.returnBook(s.borrowedBooks[i]);
                    System.out.println("Book returned successfully!");
                    return;
                }
            }
            System.out.println("Book with Serial No " + sNo + " not found in student's borrowed list.");
        }
    }
}
