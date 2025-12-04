package bubblesort23;

import java.util.Arrays;
import java.util.Scanner;

/**
 * 冒泡排序演示程序
 * 使用冒泡排序对整数数组进行升序排列
 */
public class BubbleSort {
    
    /**
     * 冒泡排序算法
     * @param arr 待排序的数组
     */
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        
        // 外层循环：控制排序轮数
        for (int i = 0; i < n - 1; i++) {
            // 内层循环：每轮比较相邻元素
            for (int j = 0; j < n - 1 - i; j++) {
                // 如果前面的元素大于后面的元素，则交换
                if (arr[j] > arr[j + 1]) {
                    // 交换元素
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    
    /**
     * 打印数组
     */
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

        System.out.println("     冒泡排序演示程序");

        


        System.out.println("\n========== 用户输入 ==========");
        System.out.print("请输入数组长度: ");
        int n = scanner.nextInt();
        
        int[] arr2 = new int[n];
        System.out.println("请输入 " + n + " 个整数（用空格或回车分隔）:");
        for (int i = 0; i < n; i++) {
            arr2[i] = scanner.nextInt();
        }
        
        System.out.print("排序前: ");
        printArray(arr2);
        
        bubbleSort(arr2);
        
        System.out.print("排序后: ");
        printArray(arr2);
        

        

        System.out.println("     演示完成！");

    }
}
