package customexception09;

import java.util.Scanner;

/**
 * 自定义异常类
 */
class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

/**
 * 自定义异常演示程序
 */
public class CustomExceptionDemo {
    
    /**
     * 检查数字是否为负数
     */
    public static void checkNumber(int number) throws NegativeNumberException {
        if (number < 0) {
            throw new NegativeNumberException("输入了负数: " + number);
        }
        System.out.println("输入的数字是: " + number);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========================================");
        System.out.println("     自定义异常演示");
        System.out.println("========================================\n");
        
        // 示例1: 正数
        System.out.println("========== 示例1: 输入正数 ==========");
        try {
            checkNumber(10);
        } catch (NegativeNumberException e) {
            System.err.println("异常: " + e.getMessage());
        }
        
        // 示例2: 负数
        System.out.println("\n========== 示例2: 输入负数 ==========");
        try {
            checkNumber(-5);
        } catch (NegativeNumberException e) {
            System.err.println("异常: " + e.getMessage());
        }
        
        // 示例3: 用户输入
        System.out.println("\n========== 示例3: 用户输入 ==========");
        System.out.print("请输入一个数字: ");
        int number = scanner.nextInt();
        
        try {
            checkNumber(number);
            System.out.println("检查通过！");
        } catch (NegativeNumberException e) {
            System.err.println("异常: " + e.getMessage());
            System.err.println("请输入非负数！");
        }
        
        scanner.close();
        
        System.out.println("\n========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
