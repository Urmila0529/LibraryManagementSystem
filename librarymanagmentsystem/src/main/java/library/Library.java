package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        // Initialize lists first
        books = new ArrayList<>();
        members = new ArrayList<>();

        // Load existing data
        books = FileHandler.loadBooks(); // static method
        members = FileHandler.loadMembers(); // static method
    }

    public void addBook(Book book) {
        books.add(book);
        FileHandler.saveBooks(books); // call static method correctly
    }

    public void displayBooks() {
        System.out.println("\n=== ALL BOOKS ===");
        books.forEach(System.out::println);
    }

    public void registerMember(Member member) {
        members.add(member);
        FileHandler.saveMembers(members); // call static method correctly
    }

    public Book findBook(String isbn) {
        return books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    public Member findMember(String id) {
        return members.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void borrowBook(String isbn, String memberId) {
        Book book = findBook(isbn);
        Member member = findMember(memberId);

        if (book == null || member == null || !book.isAvailable()) {
            System.out.println("Borrow failed!");
            return;
        }

        book.setAvailable(false);
        book.setBorrowedBy(memberId);
        book.setDueDate(LocalDate.now().plusWeeks(2));
        member.borrowBook(isbn);

        FileHandler.saveBooks(books); // static method
        FileHandler.saveMembers(members); // static method

        System.out.println("Book borrowed successfully!");
        System.out.println("Due Date: " + book.getDueDate());
    }

    public void returnBook(String isbn, String memberId) {
        Book book = findBook(isbn);
        Member member = findMember(memberId);

        if (book == null || member == null)
            return;

        if (book.isOverdue()) {
            long days = ChronoUnit.DAYS.between(book.getDueDate(), LocalDate.now());
            System.out.println("Overdue fine: ₹" + (days * 5));
        }

        book.setAvailable(true);
        book.setBorrowedBy(null);
        book.setDueDate(null);
        member.returnBook(isbn);

        FileHandler.saveBooks(books); // static method
        FileHandler.saveMembers(members); // static method

        System.out.println("Book returned successfully!");
    }

    public void statistics() {
        long available = books.stream().filter(Book::isAvailable).count();
        long overdue = books.stream().filter(Book::isOverdue).count();

        System.out.println("\n=== LIBRARY STATISTICS ===");
        System.out.println("Total Books: " + books.size());
        System.out.println("Available Books: " + available);
        System.out.println("Borrowed Books: " + (books.size() - available));
        System.out.println("Registered Members: " + members.size());
        System.out.println("Overdue Books: " + overdue);
    }
}
