package library;

import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Register Member");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. View Library Statistics");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();

                    library.addBook(new Book(isbn, title, author, year));
                    break;

                case 2:
                    library.displayBooks();
                    break;

                case 3:
                    System.out.print("Member ID: ");
                    String id = sc.nextLine();
                    System.out.print("Member Name: ");
                    String name = sc.nextLine();

                    library.registerMember(new Member(id, name));
                    break;

                case 4:
                    System.out.print("ISBN: ");
                    String borrowIsbn = sc.nextLine();
                    System.out.print("Member ID: ");
                    String memberId = sc.nextLine();

                    library.borrowBook(borrowIsbn, memberId);
                    break;

                case 5:
                    System.out.print("ISBN: ");
                    String returnIsbn = sc.nextLine();
                    System.out.print("Member ID: ");
                    String returnMemberId = sc.nextLine();

                    library.returnBook(returnIsbn, returnMemberId);
                    break;

                case 6:
                    library.statistics();
                    break;

                case 7:
                    System.out.println("Thank you for using Library Management System!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
