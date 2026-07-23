import Service.BookService;
import Service.UserService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        BookService bookService = new BookService();

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        String role = userService.login(username, password);

        if (role == null) {
            System.out.println("Invalid Login");
            return;
        }

        System.out.println("Login Successful");
        System.out.println("Role : " + role);

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice;

            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    bookService.addBook();
                    break;

                case 2:
                    bookService.viewBooks();
                    break;

                case 3:
                    bookService.searchBook();
                    break;

                case 4:
                    bookService.updateBook();
                    break;

                case 5:
                    bookService.deleteBook();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}