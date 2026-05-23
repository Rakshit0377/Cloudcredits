import java.util.ArrayList;
import java.util.Scanner;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Student> students = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    // ADD BOOK
    public void addBook() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name : ");
        String name = sc.nextLine();

        System.out.print("Enter Author Name : ");
        String author = sc.nextLine();

        books.add(new Book(id, name, author));

        System.out.println("Book Added Successfully!");
    }

    // VIEW BOOKS
    public void viewBooks() {

        if (books.size() == 0) {

            System.out.println("No Books Available");
            return;
        }

        for (Book b : books) {
            b.displayBook();
        }
    }

    // SEARCH BOOK
    public void searchBook() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getId() == id) {

                b.displayBook();
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    // REMOVE BOOK
    public void removeBook() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getId() == id) {

                books.remove(b);

                System.out.println("Book Removed Successfully!");
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    // ADD STUDENT
    public void addStudent() {

        System.out.print("Enter Student ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name : ");
        String name = sc.nextLine();

        students.add(new Student(id, name));

        System.out.println("Student Added Successfully!");
    }

    // VIEW STUDENTS
    public void viewStudents() {

        if (students.size() == 0) {

            System.out.println("No Students Available");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    // ISSUE BOOK
    public void issueBook() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Book b : books) {

            if (b.getId() == id) {

                if (b.isIssued()) {

                    System.out.println("Book Already Issued");
                    return;
                }

                System.out.print("Enter Student Name : ");
                String studentName = sc.nextLine();

                System.out.print("Enter Current Day : ");
                int day = sc.nextInt();

                b.issueBook(studentName, day);

                System.out.println("Book Issued Successfully!");
                return;
            }
        }

        System.out.println("Book Not Found");
    }

    // RETURN BOOK
    public void returnBook() {

        System.out.print("Enter Book ID : ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getId() == id) {

                if (!b.isIssued()) {

                    System.out.println("Book Was Not Issued");
                    return;
                }

                System.out.print("Enter Return Day : ");
                int returnDay = sc.nextInt();

                int totalDays = returnDay - b.getIssueDay();

                int fine = 0;

                if (totalDays > 7) {

                    fine = (totalDays - 7) * 10;
                }

                b.returnBook();

                System.out.println("Book Returned Successfully!");
                System.out.println("Fine Amount : " + fine);

                return;
            }
        }

        System.out.println("Book Not Found");
    }
}