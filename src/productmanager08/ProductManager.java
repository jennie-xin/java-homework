package productmanager08;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * 商品类
 */
class Product {
    private int id;
    private String name;
    private double price;
    
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    @Override
    public String toString() {
        return String.format("ID: %d | 名称: %s | 价格: ¥%.2f", id, name, price);
    }
}

/**
 * 商品管理系统
 */
public class ProductManager {
    private List<Product> products = new ArrayList<>();
    
    /**
     * 添加商品
     */
    public void addProduct(Product product) {
        products.add(product);
        System.out.println("商品添加成功: " + product.getName());
    }
    
    /**
     * 查询所有商品
     */
    public void listAllProducts() {
        if (products.isEmpty()) {
            System.out.println("商品列表为空");
            return;
        }
        
        System.out.println("\n========== 商品列表 ==========");
        for (Product product : products) {
            System.out.println(product);
        }
    }
    
    /**
     * 根据ID查询商品
     */
    public Product findProductById(int id) {
        for (Product product : products) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductManager manager = new ProductManager();
        
        System.out.println("========================================");
        System.out.println("     商品管理系统");
        System.out.println("========================================\n");

        // 添加示例商品
        System.out.println("========== 添加商品 ==========");
        manager.addProduct(new Product(1, "苹果", 5.5));
        manager.addProduct(new Product(2, "香蕉", 3.0));
        manager.addProduct(new Product(3, "橙子", 4.5));
        
        // 显示所有商品
        manager.listAllProducts();
        
        // 查询商品
        System.out.println("\n========== 查询商品 ==========");
        System.out.print("请输入要查询的商品ID: ");
        int searchId = scanner.nextInt();
        
        Product found = manager.findProductById(searchId);
        if (found != null) {
            System.out.println("找到商品: " + found);
        } else {
            System.out.println("未找到ID为 " + searchId + " 的商品");
        }
        
        // 添加新商品
        System.out.println("\n========== 添加新商品 ==========");
        System.out.print("请输入商品ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // 消耗换行符
        
        System.out.print("请输入商品名称: ");
        String name = scanner.nextLine();
        
        System.out.print("请输入商品价格: ");
        double price = scanner.nextDouble();
        
        manager.addProduct(new Product(id, name, price));
        
        // 显示最终商品列表
        System.out.println("\n========== 最终商品列表 ==========");
        manager.listAllProducts();
        
        scanner.close();
        
        System.out.println("\n========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
