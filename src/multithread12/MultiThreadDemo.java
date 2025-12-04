package multithread12;

/**
 * 数字线程
 */
class NumberThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("数字线程: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

/**
 * 字母线程
 */
class LetterThread extends Thread {
    @Override
    public void run() {
        for (char c = 'A'; c <= 'J'; c++) {
            System.out.println("字母线程: " + c);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

/**
 * 多线程演示程序
 */
public class MultiThreadDemo {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     多线程演示");
        System.out.println("========================================\n");
        
        // 创建线程
        NumberThread numberThread = new NumberThread();
        LetterThread letterThread = new LetterThread();
        
        System.out.println("启动两个线程...\n");
        
        // 启动线程
        numberThread.start();
        letterThread.start();
        
        // 等待线程结束
        try {
            numberThread.join();
            letterThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\n========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
