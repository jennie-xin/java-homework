package librarysystem31;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Library Management System
 */
public class LibrarySystem {
    private List<Book> books;
    private static final String DATA_FILE = "library.dat";
    
    public LibrarySystem() {
        this.books = new ArrayList<>();
        loadData();
    }
    
    /**
     * Add a book
     */
    public void addBook(String isbn, String title, String author, int copies) {
        Book existingBook = findBookByIsbn(isbn);
        if (existingBook != null) {
            System.out.println("ISBN为 " + isbn + " 的图书已存在");
            return;
        }
        
        Book book = new Book(isbn, title, author, copies);
        books.add(book);
        System.out.println("图书添加成功: " + title);
        saveData();
    }
    
    /**
     * Find book by ISBN
     */
    public Book findBookByIsbn(String isbn) {
        return books.stream()
            .filter(book -> book.getIsbn().equals(isbn))
            .findFirst()
            .orElse(null);
    }
    
    /**
     * Search books by title
     */
    public List<Book> searchByTitle(String keyword) {
        return books.stream()
            .filter(book -> book.getTitle().toLowerCase().contains(keyword.toLowerCase()))
            .collect(Collectors.toList());
    }
    
    /**
     * Borrow a book
     */
    public boolean borrowBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("未找到图书: " + isbn);
            return false;
        }
        
        if (!book.isAvailable()) {
            System.out.println("图书已借完: " + book.getTitle());
            return false;
        }
        
        book.borrowBook();
        System.out.println("借阅成功: " + book.getTitle());
        saveData();
        return true;
    }
    
    /**
     * Return a book
     */
    public boolean returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("未找到图书: " + isbn);
            return false;
        }
        
        book.returnBook();
        System.out.println("归还成功: " + book.getTitle());
        saveData();
        return true;
    }
    
    /**
     * Display all books
     */
    public void displayAllBooks() {
        System.out.println("\n========== 所有图书 ==========");
        if (books.isEmpty()) {
            System.out.println("图书馆暂无图书");
        } else {
            books.stream()
                .sorted(Comparator.comparing(Book::getIsbn))
                .forEach(System.out::println);
        }
        System.out.println("================================\n");
    }
    
    /**
     * Save data to file
     */
    private void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.err.println("保存数据失败: " + e.getMessage());
        }
    }
    
    /**
     * Load data from file
     */
    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            books = (List<Book>) ois.readObject();
            System.out.println("已加载 " + books.size() + " 本图书");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("加载数据失败: " + e.getMessage());
        }
    }
}
