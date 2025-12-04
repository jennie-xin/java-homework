package banksystem32;

import java.util.Scanner;

/**
 * 银行管理系统 - 交互式版本
 */
public class BankSystemDemo {
    private static BankSystem bankSystem = new BankSystem();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("          银行管理系统");
        System.out.println("========================================\n");
        
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = getIntInput("请输入您的选择: ");
            
            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    transfer();
                    break;
                case 5:
                    checkBalance();
                    break;
                case 6:
                    displayAccountInfo();
                    break;
                case 7:
                    bankSystem.displayAllAccounts();
                    break;
                case 0:
                    running = false;
                    System.out.println("\n感谢使用银行管理系统！");
                    System.out.println("数据已保存到 accounts.dat 文件");
                    break;
                default:
                    System.out.println("无效的选择！请重新输入。\n");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMenu() {
        System.out.println("\n========== 功能菜单 ==========");
        System.out.println("1. 创建账户");
        System.out.println("2. 存款");
        System.out.println("3. 取款");
        System.out.println("4. 转账");
        System.out.println("5. 查询余额");
        System.out.println("6. 显示账户信息");
        System.out.println("7. 显示所有账户");
        System.out.println("0. 退出系统");
        System.out.println("==============================");
    }
    
    private static void createAccount() {
        System.out.println("\n--- 创建账户 ---");
        System.out.print("请输入账户ID: ");
        String accountId = scanner.nextLine();
        System.out.print("请输入账户持有人姓名: ");
        String holderName = scanner.nextLine();
        double initialBalance = getDoubleInput("请输入初始余额: ");
        
        bankSystem.createAccount(accountId, holderName, initialBalance);
    }
    
    private static void deposit() {
        System.out.println("\n--- 存款 ---");
        System.out.print("请输入账户ID: ");
        String accountId = scanner.nextLine();
        double amount = getDoubleInput("请输入存款金额: ");
        
        bankSystem.deposit(accountId, amount);
    }
    
    private static void withdraw() {
        System.out.println("\n--- 取款 ---");
        System.out.print("请输入账户ID: ");
        String accountId = scanner.nextLine();
        double amount = getDoubleInput("请输入取款金额: ");
        
        bankSystem.withdraw(accountId, amount);
    }
    
    private static void transfer() {
        System.out.println("\n--- 转账 ---");
        System.out.print("请输入源账户ID: ");
        String fromAccountId = scanner.nextLine();
        System.out.print("请输入目标账户ID: ");
        String toAccountId = scanner.nextLine();
        double amount = getDoubleInput("请输入转账金额: ");
        
        bankSystem.transfer(fromAccountId, toAccountId, amount);
    }
    
    private static void checkBalance() {
        System.out.println("\n--- 查询余额 ---");
        System.out.print("请输入账户ID: ");
        String accountId = scanner.nextLine();
        
        double balance = bankSystem.getBalance(accountId);
        if (balance >= 0) {
            System.out.println("\n账户余额: ¥" + String.format("%.2f", balance));
        } else {
            System.out.println("账户不存在: " + accountId);
        }
    }
    
    private static void displayAccountInfo() {
        System.out.println("\n--- 账户信息 ---");
        System.out.print("请输入账户ID: ");
        String accountId = scanner.nextLine();
        
        bankSystem.displayAccountInfo(accountId);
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
                if (value < 0) {
                    System.out.println("金额不能为负数！");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("输入无效！请输入数字。");
            }
        }
    }
}
