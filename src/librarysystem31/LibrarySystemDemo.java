package librarysystem31;

import java.util.List;
import java.util.Scanner;

/**
 * 图书管理系统 - 交互式版本
 */
public class LibrarySystemDemo {
    private static LibrarySystem library = new LibrarySystem();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("          图书管理系统");
        System.out.println("========================================\n");
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("请输入您的选择: ");
            
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    library.displayAllBooks();
                    break;
                case 3:
                    borrowBook();
                    break;
                case 4:
                    returnBook();
                    break;
                case 5:
                    searchBook();
                    break;
                case 6:
                    checkBookAvailability();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n感谢使用图书管理系统！");
                    System.out.println("数据已保存到 library.dat 文件");
                    break;
                default:
                    System.out.println("无效的选择！请重新输入。\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== 功能菜单 ==========");
        System.out.println("1. 添加图书");
        System.out.println("2. 显示所有图书");
        System.out.println("3. 借阅图书");
        System.out.println("4. 归还图书");
        System.out.println("5. 搜索图书");
        System.out.println("6. 查看图书库存");
        System.out.println("0. 退出系统");
        System.out.println("==============================");
    }
    
    private static void addBook() {
        System.out.println("\n--- 添加图书 ---");
        System.out.print("请输入ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("请输入书名: ");
        String title = scanner.nextLine();
        System.out.print("请输入作者: ");
        String author = scanner.nextLine();
        int copies = getIntInput("请输入图书数量: ");
        
        library.addBook(isbn, title, author, copies);
    }
    
    private static void borrowBook() {
        System.out.println("\n--- 借阅图书 ---");
        System.out.print("请输入要借阅的图书ISBN: ");
        String isbn = scanner.nextLine();
        
        library.borrowBook(isbn);
    }
    
    private static void returnBook() {
        System.out.println("\n--- 归还图书 ---");
        System.out.print("请输入要归还的图书ISBN: ");
        String isbn = scanner.nextLine();
        
        library.returnBook(isbn);
    }
    
    private static void searchBook() {
        System.out.println("\n--- 搜索图书 ---");
        System.out.println("1. 按ISBN搜索");
        System.out.println("2. 按书名搜索");
        int choice = getIntInput("请输入您的选择: ");
        
        if (choice == 1) {
            System.out.print("请输入ISBN: ");
            String isbn = scanner.nextLine();
            Book book = library.findBookByIsbn(isbn);
            
            if (book != null) {
                System.out.println("\n找到图书:");
                System.out.println(book);
            } else {
                System.out.println("未找到ISBN为 " + isbn + " 的图书");
            }
        } else if (choice == 2) {
            System.out.print("请输入书名关键词: ");
            String keyword = scanner.nextLine();
            List<Book> books = library.searchByTitle(keyword);
            
            if (books.isEmpty()) {
                System.out.println("未找到包含 \"" + keyword + "\" 的图书");
            } else {
                System.out.println("\n找到以下图书:");
                for (Book book : books) {
                    System.out.println(book);
                }
            }
        } else {
            System.out.println("无效的选择！");
        }
    }
    
    private static void checkBookAvailability() {
        System.out.println("\n--- 查看图书库存 ---");
        System.out.print("请输入ISBN: ");
        String isbn = scanner.nextLine();
        
        Book book = library.findBookByIsbn(isbn);
        if (book != null) {
            System.out.println("\n图书: " + book.getTitle());
            System.out.println("可借数量: " + book.getAvailableCopies() + "/" + book.getTotalCopies());
            System.out.println("状态: " + (book.isAvailable() ? "可借阅" : "已借完"));
        } else {
            System.out.println("未找到ISBN为 " + isbn + " 的图书");
        }
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("输入无效！请输入数字。");
            }
        }
    }
}
