import java.util.*;
import college.Book;
import college.Books;
import college.Student;
import college.Students;

public class Library {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("******************** Welcome to the Library! ********************");

        Books ob = new Books();       // Book collection
        Students obStudent = new Students(); // Student collection

        int choice;
        int searchChoice;

        do {
            ob.dispMenu();
            choice = input.nextInt();

            switch (choice) {
                case 1: // Add book
                    Book b = new Book();
                    ob.addBook(b);
                    break;

                case 2: // Upgrade book qty
                    ob.upgradeBookQty();
                    break;

                case 3: // Search book
                    System.out.println("Press 1 to Search with Book Serial No.");
                    System.out.println("Press 2 to Search with Book's Author Name.");
                    searchChoice = input.nextInt();

                    switch (searchChoice) {
                        case 1:
                            ob.searchBySno();
                            break;
                        case 2:
                            ob.searchByAuthorName();
                            break;
                        default:
                            System.out.println("Invalid search option!");
                    }
                    break;

                case 4: 
                    ob.showAllBooks();
                    break;

                case 5: 
                    Student s = new Student();
                    obStudent.addStudent(s);
                    break;

                case 6: 
                    obStudent.showAllStudents();
                    break;

                case 7: 
                    obStudent.checkOutBook(ob);
                    break;

                case 8: 
                    obStudent.checkInBook(ob);
                    break;

                case 0: 
                    System.out.println("Exiting the system... Goodbye!");
                    break;

                default:
                    System.out.println("ENTER BETWEEN 0 TO 8.");
            }
        } while (choice != 0);

        input.close();
    }
    
}
