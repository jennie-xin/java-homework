package threadpool25;

import java.util.Random;
import java.util.concurrent.Callable;

/**
 * Callable任务类
 * 实现Callable接口，可以返回结果和抛出异常
 */
public class CallableTask implements Callable<Integer> {
    private int taskId;
    private String taskName;
    private int duration;
    
    public CallableTask(int taskId, String taskName, int duration) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.duration = duration;
    }
    
    @Override
    public Integer call() throws Exception {
        String threadName = Thread.currentThread().getName();
        System.out.println(String.format("[%s] Callable任务 #%d (%s) 开始执行...", 
            threadName, taskId, taskName));
        
        try {
            // 模拟任务执行
            Thread.sleep(duration);
            
            // 模拟任务处理并返回结果
            Random random = new Random();
            int result = random.nextInt(1000) + taskId * 100;
            
            System.out.println(String.format("[%s] Callable任务 #%d (%s) 执行完成！耗时: %dms", 
                threadName, taskId, taskName, duration));
            
            return result;
            
        } catch (InterruptedException e) {
            System.err.println(String.format("[%s] Callable任务 #%d (%s) 被中断", 
                threadName, taskId, taskName));
            Thread.currentThread().interrupt();
            throw e;
        }
    }
    
    public int getTaskId() {
        return taskId;
    }
    
    public String getTaskName() {
        return taskName;
    }
}
