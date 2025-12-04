package fileio11;

import java.io.*;
import java.util.Scanner;

/**
 * 文件读写演示程序
 */
public class FileIODemo {
    
    /**
     * 写入文件
     */
    public static void writeToFile(String filename, String content) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(content);
            System.out.println("内容已写入文件: " + filename);
        }
    }
    
    /**
     * 从文件读取
     */
    public static String readFromFile(String filename) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }
        return content.toString();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String filename = "user_data.txt";
        
        System.out.println("========================================");
        System.out.println("     文件读写演示");
        System.out.println("========================================\n");
        
        // 写入文件
        System.out.println("========== 写入文件 ==========");
        System.out.print("请输入要写入文件的内容: ");
        String userInput = scanner.nextLine();
        
        try {
            writeToFile(filename, userInput);
        } catch (IOException e) {
            System.err.println("写入文件失败: " + e.getMessage());
        }
        
        // 读取文件
        System.out.println("\n========== 读取文件 ==========");
        try {
            String content = readFromFile(filename);
            System.out.println("从文件读取的内容:");
            System.out.println(content);
        } catch (IOException e) {
            System.err.println("读取文件失败: " + e.getMessage());
        }
        
        scanner.close();
        
        System.out.println("========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
