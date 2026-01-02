package library;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    // Project root/data folder
    // Save data inside your LibraryManagementSystem folder
    private static final String DATA_DIR = System.getProperty("user.dir")
            + File.separator + "Java"
            + File.separator + "librarymanagmentsystem"
            + File.separator + "data";

    private static final String BOOKS_FILE = DATA_DIR + File.separator + "books.txt";

    private static final String MEMBERS_FILE = DATA_DIR + File.separator + "members.txt";

    // Static block runs once when class loads
    static {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    /* ================= BOOK METHODS ================= */

    public static void saveBooks(List<Book> books) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BOOKS_FILE))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Book> loadBooks() {
        File file = new File(BOOKS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Book>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading books.");
            return new ArrayList<>();
        }
    }

    /* ================= MEMBER METHODS ================= */

    public static void saveMembers(List<Member> members) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(MEMBERS_FILE))) {
            oos.writeObject(members);
        } catch (IOException e) {
            System.out.println("Error saving members.");
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Member> loadMembers() {
        File file = new File(MEMBERS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Member>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading members.");
            return new ArrayList<>();
        }
    }
}
