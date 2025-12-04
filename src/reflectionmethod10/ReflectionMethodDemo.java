package reflectionmethod10;

import java.lang.reflect.Method;

/**
 * 银行账户类（用于反射调用）
 */
class BankAccount {
    private double balance;
    
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    
    public void deposit(double amount) {
        balance += amount;
        System.out.println("存款成功！存入: ¥" + amount);
        System.out.println("当前余额: ¥" + balance);
    }
    
    public double getBalance() {
        return balance;
    }
}

/**
 * 反射调用方法演示程序
 */
public class ReflectionMethodDemo {
    public static void main(String[] args) {
        System.out.println("     反射调用方法演示");
        try {
            // 创建BankAccount对象
            BankAccount account = new BankAccount(1000.0);
            System.out.println("初始余额: ¥" + account.getBalance());
            
            // 获取Class对象
            Class<?> clazz = account.getClass();
            
            // 获取deposit方法
            Method depositMethod = clazz.getMethod("deposit", double.class);
            
            System.out.println("\n========== 使用反射调用deposit方法 ==========");
            System.out.println("方法名: " + depositMethod.getName());
            System.out.println("参数类型: " + depositMethod.getParameterTypes()[0].getSimpleName());
            
            // 调用deposit方法
            System.out.println("\n调用 deposit(500.0):");
            depositMethod.invoke(account, 500.0);
            
            System.out.println("\n调用 deposit(300.0):");
            depositMethod.invoke(account, 300.0);
            
            System.out.println("\n最终余额: ¥" + account.getBalance());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println("\n========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
