package shapesystem29;

import java.util.Scanner;

/**
 * 图形管理系统 - 交互式版本
 */
public class ShapeSystemDemo {
    private static ShapeManager manager = new ShapeManager();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("          图形管理系统");
        System.out.println("========================================\n");
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("请输入您的选择: ");
            
            switch (choice) {
                case 1:
                    addCircle();
                    break;
                case 2:
                    addRectangle();
                    break;
                case 3:
                    addTriangle();
                    break;
                case 4:
                    manager.displayAllShapes();
                    break;
                case 5:
                    manager.displayTotalArea();
                    break;
                case 6:
                    manager.displayTotalPerimeter();
                    break;
                case 7:
                    manager.sortByArea();
                    System.out.println("图形已按面积排序。");
                    manager.displayAllShapes();
                    break;
                case 8:
                    removeShape();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n感谢使用图形管理系统！");
                    break;
                default:
                    System.out.println("无效的选择！请重新输入。\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== 功能菜单 ==========");
        System.out.println("1. 添加圆形");
        System.out.println("2. 添加矩形");
        System.out.println("3. 添加三角形");
        System.out.println("4. 显示所有图形");

        System.out.println("8. 删除图形");
        System.out.println("0. 退出系统");
        System.out.println("==============================");
    }
    
    private static void addCircle() {
        System.out.println("\n--- 添加圆形 ---");
        double radius = getDoubleInput("请输入半径: ");
        
        try {
            Circle circle = new Circle(radius);
            manager.addShape(circle);
            System.out.println("圆形添加成功！");
            System.out.println("面积: " + String.format("%.2f", circle.calculateArea()));
            System.out.println("周长: " + String.format("%.2f", circle.calculatePerimeter()));
        } catch (IllegalArgumentException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }
    
    private static void addRectangle() {
        System.out.println("\n--- 添加矩形 ---");
        double width = getDoubleInput("请输入宽度: ");
        double height = getDoubleInput("请输入高度: ");
        
        try {
            Rectangle rectangle = new Rectangle(width, height);
            manager.addShape(rectangle);
            System.out.println("矩形添加成功！");
            System.out.println("面积: " + String.format("%.2f", rectangle.calculateArea()));
            System.out.println("周长: " + String.format("%.2f", rectangle.calculatePerimeter()));
        } catch (IllegalArgumentException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }
    
    private static void addTriangle() {
        System.out.println("\n--- 添加三角形 ---");
        double sideA = getDoubleInput("请输入边A: ");
        double sideB = getDoubleInput("请输入边B: ");
        double sideC = getDoubleInput("请输入边C: ");
        
        try {
            Triangle triangle = new Triangle(sideA, sideB, sideC);
            manager.addShape(triangle);
            System.out.println("三角形添加成功！");
            System.out.println("面积: " + String.format("%.2f", triangle.calculateArea()));
            System.out.println("周长: " + String.format("%.2f", triangle.calculatePerimeter()));
        } catch (IllegalArgumentException e) {
            System.out.println("错误: " + e.getMessage());
        }
    }
    
    private static void removeShape() {
        if (manager.getShapeCount() == 0) {
            System.out.println("\n暂无图形可删除。");
            return;
        }
        
        manager.displayAllShapes();
        int index = getIntInput("\n请输入要删除的图形编号（输入0取消）: ");
        
        if (index == 0) {
            System.out.println("操作已取消。");
            return;
        }
        
        if (manager.removeShape(index - 1)) {
            System.out.println("图形删除成功！");
        } else {
            System.out.println("无效的图形编号！");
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
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("输入无效！请输入数字。");
            }
        }
    }
}
