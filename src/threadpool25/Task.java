package threadpool25;

import java.util.Random;

/**
 * 任务类
 * 实现Runnable接口，模拟耗时任务
 */
public class Task implements Runnable {
    private int taskId;
    private String taskName;
    private int duration; // 任务执行时长（毫秒）
    
    public Task(int taskId, String taskName, int duration) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.duration = duration;
    }
    
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(String.format("[%s] 任务 #%d (%s) 开始执行...", 
            threadName, taskId, taskName));
        
        try {
            // 模拟任务执行
            Thread.sleep(duration);
            
            // 模拟任务处理
            int result = processTask();
            
            System.out.println(String.format("[%s] 任务 #%d (%s) 执行完成！耗时: %dms, 结果: %d", 
                threadName, taskId, taskName, duration, result));
                
        } catch (InterruptedException e) {
            System.err.println(String.format("[%s] 任务 #%d (%s) 被中断", 
                threadName, taskId, taskName));
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * 模拟任务处理逻辑
     */
    private int processTask() {
        Random random = new Random();
        return random.nextInt(1000);
    }
    
    public int getTaskId() {
        return taskId;
    }
    
    public String getTaskName() {
        return taskName;
    }
    
    public int getDuration() {
        return duration;
    }
}
