package threadpool25;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

/**
 * 线程池演示程序
 * 展示ExecutorService的各种使用方式
 */
public class ThreadPoolDemo {
    
    public static void main(String[] args) {

        System.out.println("     线程池演示");
        // 固定大小线程池
        demo1_FixedThreadPool();
        // 自定义线程池
        demo8_CustomThreadPool();
        System.out.println("     所有演示完成！");
    }
    
    /**
     *  固定大小线程池
     * 创建固定数量的线程，适合负载较重的服务器
     */
    private static void demo1_FixedThreadPool() {
        System.out.println("\n========== 示例1: 固定大小线程池 ==========");
        System.out.println("创建包含3个线程的固定线程池\n");
        
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // 提交5个任务
        for (int i = 1; i <= 5; i++) {
            Task task = new Task(i, "固定池任务-" + i, 1000);
            executor.submit(task);
        }
        
        // 关闭线程池
        shutdownAndAwait(executor, "固定线程池");
    }
    

    /**
     * 示例8: 自定义线程池
     * 使用ThreadPoolExecutor创建自定义配置的线程池
     */
    private static void demo8_CustomThreadPool() {
        System.out.println("\n========== 自定义线程池 ==========");
        System.out.println("使用ThreadPoolExecutor创建自定义线程池\n");
        
        // 自定义线程池参数
        int corePoolSize = 2;        // 核心线程数
        int maximumPoolSize = 4;     // 最大线程数
        long keepAliveTime = 60;     // 空闲线程存活时间
        TimeUnit unit = TimeUnit.SECONDS;
        BlockingQueue<Runnable> workQueue = new LinkedBlockingQueue<>(10); // 任务队列
        
        ThreadPoolExecutor executor = new ThreadPoolExecutor(
            corePoolSize,
            maximumPoolSize,
            keepAliveTime,
            unit,
            workQueue,
            new ThreadPoolExecutor.CallerRunsPolicy() // 拒绝策略
        );
        
        System.out.println(String.format("线程池配置: 核心线程=%d, 最大线程=%d, 队列容量=%d\n",
            corePoolSize, maximumPoolSize, workQueue.remainingCapacity()));
        
        // 提交6个任务
        for (int i = 1; i <= 6; i++) {
            Task task = new Task(i, "自定义池任务-" + i, 1000);
            executor.submit(task);
            
            // 显示线程池状态
            System.out.println(String.format("提交任务 #%d - 活跃线程: %d, 队列大小: %d, 已完成: %d",
                i, executor.getActiveCount(), executor.getQueue().size(), executor.getCompletedTaskCount()));
        }
        
        System.out.println();
        shutdownAndAwait(executor, "自定义线程池");
        
        // 显示最终统计
        System.out.println(String.format("\n线程池统计: 总任务数=%d, 已完成=%d",
            executor.getTaskCount(), executor.getCompletedTaskCount()));
    }
    
    /**
     * 关闭线程池并等待任务完成
     */
    private static void shutdownAndAwait(ExecutorService executor, String poolName) {
        System.out.println("\n关闭" + poolName + "...");
        executor.shutdown(); // 不再接受新任务
        
        try {
            // 等待所有任务完成，最多等待10秒
            if (!executor.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println(poolName + "未能在10秒内完成，强制关闭");
                executor.shutdownNow(); // 强制关闭
            } else {
                System.out.println(poolName + "已成功关闭");
            }
        } catch (InterruptedException e) {
            System.err.println(poolName + "关闭时被中断");
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
