package bankaccount07;

import java.util.Scanner;

/**
 * 银行账户类
 */
class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    
    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }
    
    /**
     * 存款
     */
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("存款成功！存入: ¥" + amount);
        } else {
            System.out.println("存款金额必须大于0");
        }
    }
    
    /**
     * 取款
     */
    public void withdraw(double amount) {
        if (amount > 0) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println("取款成功！取出: ¥" + amount);
            } else {
                System.out.println("余额不足！当前余额: ¥" + balance);
            }
        } else {
            System.out.println("取款金额必须大于0");
        }
    }
    
    /**
     * 查看余额
     */
    public void checkBalance() {
        System.out.println("当前余额: ¥" + balance);
    }
    
    public void displayInfo() {
        System.out.println("========================================");
        System.out.println("账户号码: " + accountNumber);
        System.out.println("账户持有人: " + accountHolder);
        System.out.println("当前余额: ¥" + balance);
        System.out.println("========================================");
    }
}

/**
 * 银行账户演示程序
 */
public class BankAccountDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("     银行账户管理系统");
        System.out.println("========================================\n");
        
        // 创建账户
        BankAccount account = new BankAccount("6222021234567890", "张三", 1000.0);
        
        System.out.println("========== 账户信息 ==========");
        account.displayInfo();
        

        
        // 用户交互
        System.out.println("\n========== 用户操作 ==========");
        System.out.println("请选择操作:");
        System.out.println("1. 存款");
        System.out.println("2. 取款");
        System.out.println("3. 查看余额");
        System.out.print("请输入选项 (1-3): ");
        
        int choice = scanner.nextInt();
        
        switch (choice) {
            case 1:
                System.out.print("请输入存款金额: ");
                double depositAmount = scanner.nextDouble();
                account.deposit(depositAmount);
                account.checkBalance();
                break;
            case 2:
                System.out.print("请输入取款金额: ");
                double withdrawAmount = scanner.nextDouble();
                account.withdraw(withdrawAmount);
                account.checkBalance();
                break;
            case 3:
                account.checkBalance();
                break;
            default:
                System.out.println("无效选项");
        }
        
        System.out.println("\n========== 最终账户信息 ==========");
        account.displayInfo();
        
        scanner.close();
        
        System.out.println("\n========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
