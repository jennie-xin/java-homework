package wordcount20;

import java.io.*;
import java.util.Scanner;

/**
 * 单词统计程序
 * 读取文本文件并统计单词数量
 */
public class WordCount {
    
    /**
     * 统计文件中的单词数量
     * @param filename 文件名
     * @return 单词数量
     */
    public static int countWords(String filename) throws IOException {
        int wordCount = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            
            // 逐行读取文件
            while ((line = reader.readLine()) != null) {
                // 按空白字符分割单词
                String[] words = line.trim().split("\\s+");
                
                // 如果行不为空，统计单词数
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }
        }
        
        return wordCount;
    }
    
    /**
     * 统计文件的详细信息
     */
    public static void countFileStats(String filename) throws IOException {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length();
                
                // 统计单词
                String[] words = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    wordCount += words.length;
                }
            }
        }
        
        System.out.println("\n========== 文件统计信息 ==========");
        System.out.println("文件名: " + filename);
        System.out.println("行数: " + lineCount);
        System.out.println("单词数: " + wordCount);
        System.out.println("字符数: " + charCount);
        System.out.println("================================\n");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("     文件单词统计程序");

        // 示例1: 统计预定义文件
        System.out.println("========== 统计示例文件 ==========");
        String sampleFile = "sample.txt";

        // 创建示例文件
        createSampleFile(sampleFile);

        try {
            int wordCount = countWords(sampleFile);
            System.out.println("文件 '" + sampleFile + "' 包含 " + wordCount + " 个单词");

            // 显示详细统计
            countFileStats(sampleFile);

        } catch (IOException e) {
            System.err.println("读取文件时出错: " + e.getMessage());
        }

        // 示例2: 统计用户指定文件
        System.out.println("========== 示例2: 统计用户文件 ==========");
        System.out.print("请输入要统计的文件名: ");
        String userFile = scanner.nextLine();
        
        if (!userFile.isEmpty()) {
            try {
                int wordCount = countWords(userFile);
                System.out.println("\n文件 '" + userFile + "' 包含 " + wordCount + " 个单词");
                
                // 显示详细统计
                countFileStats(userFile);
                
            } catch (FileNotFoundException e) {
                System.err.println("错误: 文件 '" + userFile + "' 不存在");
            } catch (IOException e) {
                System.err.println("读取文件时出错: " + e.getMessage());
            }
        }
        
        scanner.close();


        System.out.println("     程序结束");

    }
    
    /**
     * 创建示例文件
     */
    private static void createSampleFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("Hello World");
            writer.println("This is a sample text file.");
            writer.println("It contains multiple lines.");
            writer.println("We will count the words in this file.");
            writer.println("");
            writer.println("Java programming is fun!");
            
            System.out.println("✓ 示例文件已创建: " + filename + "\n");
            
        } catch (IOException e) {
            System.err.println("创建示例文件时出错: " + e.getMessage());
        }
    }
}
