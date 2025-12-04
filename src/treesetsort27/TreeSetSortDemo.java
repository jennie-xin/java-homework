package treesetsort27;

import java.util.*;

/**
 * TreeSet自动排序演示程序
 * TreeSet会自动对元素进行排序（升序）并去除重复元素
 */
public class TreeSetSortDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("========== TreeSet自动排序演示 ==========\n");
        
        // 示例1: 基本整数排序
        System.out.println("========== 基本整数排序 ==========");
        TreeSet<Integer> numbers = new TreeSet<>();
        
        System.out.print("请输入整数个数: ");
        int count = scanner.nextInt();
        
        System.out.println("请输入 " + count + " 个整数（用空格或回车分隔）:");
        for (int i = 0; i < count; i++) {
            int num = scanner.nextInt();
            numbers.add(num);
        }
        
        System.out.println("\n输入完成！TreeSet已自动排序并去重。");
        System.out.println("排序后的结果（升序）: " + numbers);
        System.out.println("元素个数: " + numbers.size());
        

        scanner.close();
        System.out.println("\n程序执行完毕！");
    }
}
