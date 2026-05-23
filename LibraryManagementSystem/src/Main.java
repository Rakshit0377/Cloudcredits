import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        String username = "admin";
        String password = "1234";

        System.out.println(" LIBRARY MANAGEMENT SYSTEM");

        System.out.print("Enter Username : ");
        String user = sc.nextLine();

        System.out.print("Enter Password : ");
        String pass = sc.nextLine();

        if (!user.equals(username) || !pass.equals(password)) {

            System.out.println("Invalid Credentials");
            return;
        }

        while (true) {

            System.out.println("\n MENU ");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Add Student");
            System.out.println("6. View Students");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.addBook();
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    library.searchBook();
                    break;

                case 4:
                    library.removeBook();
                    break;

                case 5:
                    library.addStudent();
                    break;

                case 6:
                    library.viewStudents();
                    break;

                case 7:
                    library.issueBook();
                    break;

                case 8:
                    library.returnBook();
                    break;

                case 9:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}