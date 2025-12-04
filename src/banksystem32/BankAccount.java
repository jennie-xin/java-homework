package banksystem32;

import java.io.Serializable;

/**
 * 银行账户类
 * 实现Serializable接口以支持序列化存储
 */
public class BankAccount implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String accountId;      // 账户ID
    private String username;       // 用户名
    private double balance;        // 余额
    
    public BankAccount(String accountId, String username, double initialBalance) {
        this.accountId = accountId;
        this.username = username;
        this.balance = initialBalance;
    }
    
    // Getter方法
    public String getAccountId() {
        return accountId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public double getBalance() {
        return balance;
    }
    
    /**
     * 存款操作（线程安全由外部同步块保证）
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("存款金额必须大于0");
        }
        balance += amount;
    }
    
    /**
     * 取款操作（线程安全由外部同步块保证）
     */
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("取款金额必须大于0");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("余额不足");
        }
        balance -= amount;
    }
    
    @Override
    public String toString() {
        return String.format("账户ID: %s, 用户名: %s, 余额: %.2f", accountId, username, balance);
    }
}
