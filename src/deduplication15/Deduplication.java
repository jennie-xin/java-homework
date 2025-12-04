package deduplication15;

import java.util.*;

/**
 * 集合去重程序
 * 使用ArrayList存储数字并移除重复元素
 */
public class Deduplication {
    
    /**
     * 使用HashSet去重
     */
    public static List<Integer> removeDuplicates(List<Integer> list) {
        // 使用LinkedHashSet保持插入顺序
        Set<Integer> set = new LinkedHashSet<>(list);
        return new ArrayList<>(set);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("     集合去重程序");
        //  用户输入
        System.out.println("========== 用户输入 ==========");
        System.out.print("请输入数字个数: ");
        int n = scanner.nextInt();
        
        List<Integer> list2 = new ArrayList<>();
        System.out.println("请输入 " + n + " 个整数（用空格或回车分隔）:");
        for (int i = 0; i < n; i++) {
            list2.add(scanner.nextInt());
        }
        System.out.println("原始列表: " + list2);
        System.out.println("元素个数: " + list2.size());
        List<Integer> result2 = removeDuplicates(list2);
        System.out.println("去重后: " + result2);
        System.out.println("元素个数: " + result2.size());
        System.out.println("移除了 " + (list2.size() - result2.size()) + " 个重复元素\n");
        
        // 示例3: 无重复元素
        System.out.println("==========  无重复元素 ==========");
        List<Integer> list3 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        
        System.out.println("原始列表: " + list3);
        List<Integer> result3 = removeDuplicates(list3);
        System.out.println("去重后: " + result3);
        System.out.println("结果: 无重复元素\n");
        
        // 示例4: 全部重复
        System.out.println("==========  全部重复 ==========");
        List<Integer> list4 = new ArrayList<>(Arrays.asList(5, 5, 5, 5, 5));
        System.out.println("原始列表: " + list4);
        List<Integer> result4 = removeDuplicates(list4);
        System.out.println("去重后: " + result4);
        System.out.println("结果: 只保留1个元素\n");
        scanner.close();
        System.out.println("     程序结束");
    }
}
