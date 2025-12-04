package charcount22;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * 字符统计程序
 * 使用HashMap统计字符串中每个字符的出现次数
 */
public class CharCount {
    
    /**
     * 统计字符出现次数
     * @param str 输入字符串
     * @return 字符及其出现次数的映射
     */
    public static Map<Character, Integer> countCharacters(String str) {
        Map<Character, Integer> charMap = new HashMap<>();
        
        // 遍历字符串中的每个字符
        for (char c : str.toCharArray()) {
            // 如果字符已存在，次数+1；否则设置为1
            charMap.put(c, charMap.getOrDefault(c, 0) + 1);
        }
        
        return charMap;
    }
    
    /**
     * 显示统计结果
     */
    public static void displayResult(Map<Character, Integer> charMap) {
        System.out.println("\n========== 统计结果 ==========");
        System.out.println("字符\t出现次数");
        System.out.println("-------------------");
        
        for (Map.Entry<Character, Integer> entry : charMap.entrySet()) {
            char c = entry.getKey();
            int count = entry.getValue();
            
            // 特殊字符显示
            if (c == ' ') {
                System.out.println("空格\t" + count);
            } else if (c == '\n') {
                System.out.println("换行\t" + count);
            } else if (c == '\t') {
                System.out.println("制表符\t" + count);
            } else {
                System.out.println(c + "\t" + count);
            }
        }
        System.out.println("==============================\n");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        

        System.out.println("     HashMap字符统计程序");

        

        // 用户输入
        System.out.println("\n==========  用户输入 ==========");
        System.out.print("请输入一个字符串: ");
        String str5 = scanner.nextLine();
        
        if (!str5.isEmpty()) {
            System.out.println("输入字符串: \"" + str5 + "\"");
            
            Map<Character, Integer> result5 = countCharacters(str5);
            displayResult(result5);
            
            System.out.println("字符总数: " + str5.length());
            System.out.println("不同字符数: " + result5.size());
            
            // 找出出现次数最多的字符
            char maxChar = ' ';
            int maxCount = 0;
            for (Map.Entry<Character, Integer> entry : result5.entrySet()) {
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    maxChar = entry.getKey();
                }
            }
            
            System.out.println("出现次数最多的字符: '" + maxChar + "' (出现 " + maxCount + " 次)");
        }
        
        scanner.close();
        

        System.out.println("     演示完成！");

    }
}
