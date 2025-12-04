package banksystem32;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * 银行系统管理类
 * 使用HashMap存储账户信息，支持线程安全操作和文件持久化
 */
public class BankSystem {
    private Map<String, BankAccount> accounts;  // 使用HashMap存储账户
    private static final String DATA_FILE = "accounts.dat";  // 数据文件名
    
    public BankSystem() {
        accounts = new HashMap<>();
        loadAccounts();  // 启动时加载账户数据
    }
    
    /**
     * 创建新账户
     */
    public synchronized boolean createAccount(String accountId, String username, double initialBalance) {
        if (accounts.containsKey(accountId)) {
            System.out.println("账户ID已存在: " + accountId);
            return false;
        }
        
        BankAccount account = new BankAccount(accountId, username, initialBalance);
        accounts.put(accountId, account);
        saveAccounts();  // 保存到文件
        System.out.println("账户创建成功: " + account);
        return true;
    }
    
    /**
     * 存款操作（线程安全）
     */
    public void deposit(String accountId, double amount) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println("账户不存在: " + accountId);
            return;
        }
        
        // 使用同步块保证线程安全
        synchronized (account) {
            try {
                account.deposit(amount);
                System.out.println(String.format("存款成功 - 账户: %s, 金额: %.2f, 当前余额: %.2f", 
                    accountId, amount, account.getBalance()));
                saveAccounts();  // 保存到文件
            } catch (IllegalArgumentException e) {
                System.out.println("存款失败: " + e.getMessage());
            }
        }
    }
    
    /**
     * 取款操作（线程安全）
     */
    public void withdraw(String accountId, double amount) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println("账户不存在: " + accountId);
            return;
        }
        
        // 使用同步块保证线程安全
        synchronized (account) {
            try {
                account.withdraw(amount);
                System.out.println(String.format("取款成功 - 账户: %s, 金额: %.2f, 当前余额: %.2f", 
                    accountId, amount, account.getBalance()));
                saveAccounts();  // 保存到文件
            } catch (IllegalArgumentException e) {
                System.out.println("取款失败: " + e.getMessage());
            }
        }
    }
    
    /**
     * 查询余额
     */
    public void checkBalance(String accountId) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println("账户不存在: " + accountId);
            return;
        }
        
        synchronized (account) {
            System.out.println(String.format("账户 %s 当前余额: %.2f", accountId, account.getBalance()));
        }
    }
    
    /**
     * 显示所有账户信息
     */
    public synchronized void displayAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("系统中暂无账户");
            return;
        }
        
        System.out.println("\n========== 所有账户信息 ==========");
        for (BankAccount account : accounts.values()) {
            System.out.println(account);
        }
        System.out.println("================================\n");
    }
    
    /**
     * 将账户信息保存到文件（数据持久化）
     */
    private synchronized void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("保存账户数据失败: " + e.getMessage());
        }
    }
    
    /**
     * 从文件加载账户信息
     */
    @SuppressWarnings("unchecked")
    private void loadAccounts() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("数据文件不存在，初始化空账户系统");
            return;
        }
        
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            accounts = (Map<String, BankAccount>) ois.readObject();
            System.out.println("成功加载 " + accounts.size() + " 个账户");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("加载账户数据失败: " + e.getMessage());
            accounts = new HashMap<>();
        }
    }
    
    /**
     * 转账操作
     */
    public synchronized void transfer(String fromAccountId, String toAccountId, double amount) {
        BankAccount fromAccount = accounts.get(fromAccountId);
        BankAccount toAccount = accounts.get(toAccountId);
        
        if (fromAccount == null) {
            System.out.println("源账户不存在: " + fromAccountId);
            return;
        }
        
        if (toAccount == null) {
            System.out.println("目标账户不存在: " + toAccountId);
            return;
        }
        
        try {
            fromAccount.withdraw(amount);
            toAccount.deposit(amount);
            System.out.println(String.format("转账成功 - 从 %s 转至 %s, 金额: %.2f", 
                fromAccountId, toAccountId, amount));
            saveAccounts();
        } catch (IllegalArgumentException e) {
            System.out.println("转账失败: " + e.getMessage());
        }
    }
    
    /**
     * 获取账户余额
     */
    public double getBalance(String accountId) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            return -1;
        }
        return account.getBalance();
    }
    
    /**
     * 显示账户详细信息
     */
    public void displayAccountInfo(String accountId) {
        BankAccount account = accounts.get(accountId);
        if (account == null) {
            System.out.println("账户不存在: " + accountId);
            return;
        }
        
        System.out.println("\n========== Account Information ==========");
        System.out.println(account);
        System.out.println("=========================================\n");
    }
}
