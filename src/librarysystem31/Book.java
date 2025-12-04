package librarysystem31;

import java.io.Serializable;

/**
 * Book class
 */
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String isbn;
    private String title;
    private String author;
    private int totalCopies;
    private int availableCopies;
    
    public Book(String isbn, String title, String author, int totalCopies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }
    
    public String getIsbn() {
        return isbn;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public int getTotalCopies() {
        return totalCopies;
    }
    
    public int getAvailableCopies() {
        return availableCopies;
    }
    
    public boolean isAvailable() {
        return availableCopies > 0;
    }
    
    public void borrowBook() {
        if (availableCopies > 0) {
            availableCopies--;
        }
    }
    
    public void returnBook() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        }
    }
    
    @Override
    public String toString() {
        return String.format("ISBN: %s | 书名: %s | 作者: %s | 可借: %d/%d", 
            isbn, title, author, availableCopies, totalCopies);
    }
}
