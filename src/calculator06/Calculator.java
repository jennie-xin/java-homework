package calculator06;
import java.util.Scanner;
public class Calculator {
    public static double calculate(double num1, double num2, char operator) {
        switch (operator) {
            case '+':
                return num1 + num2;
            case '-':
                return num1 - num2;
            case '*':
                return num1 * num2;
            case '/':
                if (num2 == 0) {
                    throw new ArithmeticException("除数不能为0");
                }
                return num1 / num2;
            default:
                throw new IllegalArgumentException("无效的运算符: " + operator);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("     简单计算器");
        System.out.println("========================================\n");
        System.out.print("请输入第一个数字: ");
        double num1 = scanner.nextDouble();
        System.out.print("请输入运算符 (+, -, *, /): ");
        char operator = scanner.next().charAt(0);
        System.out.print("请输入第二个数字: ");
        double num2 = scanner.nextDouble();
        try {
            double result = calculate(num1, num2, operator);
            System.out.println("\n结果: " + num1 + " " + operator + " " + num2 + " = " + result);
        } catch (Exception e) {
            System.err.println("错误: " + e.getMessage());
        }
        scanner.close();
        System.out.println("     程序结束");
    }
}
