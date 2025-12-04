package mergearray16;

import java.util.*;

/**
 * 合并有序数组程序
 * 将两个有序数组合并为一个有序数组
 */
public class MergeArray {
    
    /**
     * 合并两个有序数组
     */
    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;
        
        // 比较两个数组的元素，将较小的放入结果数组
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }
        
        // 将剩余元素复制到结果数组
        while (i < arr1.length) {
            result[k++] = arr1[i++];
        }
        
        while (j < arr2.length) {
            result[k++] = arr2[j++];
        }
        
        return result;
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

        System.out.println("     合并有序数组程序");

        // 不同长度
        System.out.println("==========  不同长度 ==========");
        int[] arr3 = {1, 2, 3};
        int[] arr4 = {4, 5, 6, 7, 8};
        
        System.out.print("数组1: ");
        printArray(arr3);
        System.out.print("数组2: ");
        printArray(arr4);
        
        int[] result2 = mergeSortedArrays(arr3, arr4);
        
        System.out.print("合并后: ");
        printArray(result2);
        System.out.println();
        
        // 示例3: 有重复元素
        System.out.println("==========  有重复元素 ==========");
        int[] arr5 = {1, 3, 5};
        int[] arr6 = {2, 3, 4};
        
        System.out.print("数组1: ");
        printArray(arr5);
        System.out.print("数组2: ");
        printArray(arr6);
        
        int[] result3 = mergeSortedArrays(arr5, arr6);
        System.out.print("合并后: ");
        printArray(result3);
        System.out.println();
        // 示例4: 用户输入
        System.out.println("========== 用户输入 ==========");
        System.out.print("请输入第一个数组的长度: ");
        int n1 = scanner.nextInt();
        int[] userArr1 = new int[n1];
        System.out.println("请输入 " + n1 + " 个有序整数:");
        for (int i = 0; i < n1; i++) {
            userArr1[i] = scanner.nextInt();
        }
        System.out.print("请输入第二个数组的长度: ");
        int n2 = scanner.nextInt();
        int[] userArr2 = new int[n2];
        System.out.println("请输入 " + n2 + " 个有序整数:");
        for (int i = 0; i < n2; i++) {
            userArr2[i] = scanner.nextInt();
        }
        System.out.print("数组1: ");
        printArray(userArr1);
        System.out.print("数组2: ");
        printArray(userArr2);
        int[] result4 = mergeSortedArrays(userArr1, userArr2);
        System.out.print("合并后: ");
        printArray(result4);
        scanner.close();
        System.out.println("     程序结束");

    }
}
