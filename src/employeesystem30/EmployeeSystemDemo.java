package employeesystem30;

import java.util.Scanner;

/**
 * 员工管理系统 - 交互式版本
 */
public class EmployeeSystemDemo {
    private static Company company = new Company();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("          员工管理系统");
        System.out.println("========================================\n");
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("请输入您的选择: ");
            
            switch (choice) {
                case 1:
                    addFullTimeEmployee();
                    break;
                case 2:
                    addPartTimeEmployee();
                    break;
                case 3:
                    addSalesEmployee();
                    break;
                case 4:
                    company.displayAllEmployees();
                    break;
                case 5:
                    searchEmployee();
                    break;
                case 6:
                    removeEmployee();
                    break;
                case 7:
                    displaySalaryStatistics();
                    break;
                case 8:
                    sortBySalary();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n感谢使用员工管理系统！");
                    break;
                default:
                    System.out.println("无效的选择！请重新输入。\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== 功能菜单 ==========");
        System.out.println("1. 添加全职员工");
        System.out.println("2. 添加兼职员工");
        System.out.println("3. 添加销售员工");
        System.out.println("4. 显示所有员工");
        System.out.println("5. 搜索员工");
        System.out.println("6. 删除员工");
        System.out.println("7. 工资统计");
        System.out.println("8. 按工资排序");
        System.out.println("0. 退出系统");
        System.out.println("==============================");
    }
    
    private static void addFullTimeEmployee() {
        System.out.println("\n--- 添加全职员工 ---");
        System.out.print("请输入员工ID: ");
        String id = scanner.nextLine();
        System.out.print("请输入姓名: ");
        String name = scanner.nextLine();
        double monthlySalary = getDoubleInput("请输入月薪: ");
        double bonus = getDoubleInput("请输入奖金: ");
        
        Employee emp = new FullTimeEmployee(id, name, monthlySalary, bonus);
        company.addEmployee(emp);
    }
    
    private static void addPartTimeEmployee() {
        System.out.println("\n--- 添加兼职员工 ---");
        System.out.print("请输入员工ID: ");
        String id = scanner.nextLine();
        System.out.print("请输入姓名: ");
        String name = scanner.nextLine();
        double hourlyRate = getDoubleInput("请输入时薪: ");
        double hoursWorked = getDoubleInput("请输入工作小时数: ");
        
        Employee emp = new PartTimeEmployee(id, name, hourlyRate, hoursWorked);
        company.addEmployee(emp);
    }
    
    private static void addSalesEmployee() {
        System.out.println("\n--- 添加销售员工 ---");
        System.out.print("请输入员工ID: ");
        String id = scanner.nextLine();
        System.out.print("请输入姓名: ");
        String name = scanner.nextLine();
        double baseSalary = getDoubleInput("请输入底薪: ");
        double salesAmount = getDoubleInput("请输入销售额: ");
        
        Employee emp = new SalesEmployee(id, name, baseSalary, salesAmount);
        company.addEmployee(emp);
    }
    
    private static void searchEmployee() {
        System.out.println("\n--- 搜索员工 ---");
        System.out.print("请输入员工ID: ");
        String id = scanner.nextLine();
        
        Employee emp = company.findEmployee(id);
        if (emp != null) {
            System.out.println("\n找到员工:");
            System.out.println(emp.getEmployeeInfo());
        } else {
            System.out.println("未找到ID为 " + id + " 的员工");
        }
    }
    
    private static void removeEmployee() {
        System.out.println("\n--- 删除员工 ---");
        System.out.print("请输入要删除的员工ID: ");
        String id = scanner.nextLine();
        
        if (company.removeEmployee(id)) {
            System.out.println("员工删除成功！");
        } else {
            System.out.println("未找到ID为 " + id + " 的员工");
        }
    }
    
    private static void displaySalaryStatistics() {
        System.out.println("\n========== 工资统计 ==========");
        System.out.println("员工总数: " + company.getEmployeeCount());
        System.out.println("工资总额: ¥" + String.format("%.2f", company.calculateTotalSalary()));
        System.out.println("平均工资: ¥" + String.format("%.2f", company.calculateAverageSalary()));
        
        Employee highest = company.getHighestPaidEmployee();
        Employee lowest = company.getLowestPaidEmployee();
        
        if (highest != null) {
            System.out.println("\n最高工资: " + highest.getName() + " - ¥" + 
                String.format("%.2f", highest.calculateSalary()));
        }
        
        if (lowest != null) {
            System.out.println("最低工资: " + lowest.getName() + " - ¥" + 
                String.format("%.2f", lowest.calculateSalary()));
        }
        System.out.println("==============================");
    }
    
    private static void sortBySalary() {
        company.sortBySalary();
        System.out.println("\n员工已按工资排序（从低到高）。");
        company.displayAllEmployees();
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
