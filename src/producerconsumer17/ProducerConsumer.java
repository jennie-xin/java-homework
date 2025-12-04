package producerconsumer17;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 生产者消费者模型
 * 使用wait()和notify()机制实现线程同步
 */
public class ProducerConsumer {
    
    /**
     * 共享缓冲区
     */
    static class Buffer {
        private Queue<Integer> queue = new LinkedList<>();
        private int capacity;
        
        public Buffer(int capacity) {
            this.capacity = capacity;
        }
        
        /**
         * 生产者生产产品
         */
        public synchronized void produce(int value) throws InterruptedException {
            // 如果缓冲区满了，等待
            while (queue.size() == capacity) {
                System.out.println("[生产者] 缓冲区已满，等待...");
                wait();
            }
            
            // 生产产品
            queue.add(value);
            System.out.println("[生产者] 生产: " + value + " | 缓冲区: " + queue.size() + "/" + capacity);
            
            // 通知消费者
            notifyAll();
        }
        
        /**
         * 消费者消费产品
         */
        public synchronized int consume() throws InterruptedException {
            // 如果缓冲区空了，等待
            while (queue.isEmpty()) {
                System.out.println("[消费者] 缓冲区为空，等待...");
                wait();
            }
            
            // 消费产品
            int value = queue.poll();
            System.out.println("[消费者] 消费: " + value + " | 缓冲区: " + queue.size() + "/" + capacity);
            
            // 通知生产者
            notifyAll();
            
            return value;
        }
    }
    
    /**
     * 生产者线程
     */
    static class Producer implements Runnable {
        private Buffer buffer;
        private int count;
        
        public Producer(Buffer buffer, int count) {
            this.buffer = buffer;
            this.count = count;
        }
        
        @Override
        public void run() {
            try {
                for (int i = 1; i <= count; i++) {
                    buffer.produce(i);
                    Thread.sleep(500);  // 模拟生产时间
                }
                System.out.println("[生产者] 完成生产\n");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    /**
     * 消费者线程
     */
    static class Consumer implements Runnable {
        private Buffer buffer;
        private int count;
        
        public Consumer(Buffer buffer, int count) {
            this.buffer = buffer;
            this.count = count;
        }
        
        @Override
        public void run() {
            try {
                for (int i = 0; i < count; i++) {
                    buffer.consume();
                    Thread.sleep(1000);  // 模拟消费时间
                }
                System.out.println("[消费者] 完成消费\n");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("     生产者-消费者模型");
        System.out.println("========================================\n");
        
        // 创建缓冲区（容量为3）
        Buffer buffer = new Buffer(3);
        
        System.out.println("缓冲区容量: 3");
        System.out.println("生产者生产: 10个产品");
        System.out.println("消费者消费: 10个产品");
        System.out.println("生产速度: 500ms/个");
        System.out.println("消费速度: 1000ms/个\n");
        System.out.println("========================================\n");
        
        // 创建生产者和消费者线程
        Thread producer = new Thread(new Producer(buffer, 10));
        Thread consumer = new Thread(new Consumer(buffer, 10));
        
        // 启动线程
        producer.start();
        consumer.start();
        
        // 等待线程结束
        try {
            producer.join();
            consumer.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("========================================");
        System.out.println("     程序结束");
        System.out.println("========================================");
    }
}
