package reversearray13;
import java.util.Arrays;
import java.util.Scanner;
public class ReverseArray {
    public static void reverseArray(int[] arr) {
        System.out.print("逆序输出: [");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i]);
            if (i > 0) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("     数组逆序输出");
        System.out.println("\n==========  用户输入 ==========");
        System.out.print("请输入数组长度: ");
        int n = scanner.nextInt();
        int[] arr2 = new int[n];
        System.out.println("请输入 " + n + " 个整数:");
        for (int i = 0; i < n; i++) {
            arr2[i] = scanner.nextInt();
        }
        System.out.println("原始数组: " + Arrays.toString(arr2));
        reverseArray(arr2);
        scanner.close();
        System.out.println("     程序结束");
    }
}
