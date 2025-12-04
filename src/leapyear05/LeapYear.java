package leapyear05;
import java.util.Scanner;
public class LeapYear {
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("     闰年判断程序");
        System.out.println("\n========== 用户输入 ==========");
        System.out.print("请输入年份: ");
        int year = scanner.nextInt();
        boolean result = isLeapYear(year);
        System.out.println("\n" + year + "年是" + (result ? "闰年 ✓" : "平年"));
        if (result) {
            System.out.println("该年有366天");
        } else {
            System.out.println("该年有365天");
        }
        scanner.close();
        System.out.println("     程序结束");
    }
}
