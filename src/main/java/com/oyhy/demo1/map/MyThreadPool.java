package com.oyhy.demo1.map;

/**
 * @author ouyanghongyan
 * @description
 * @date 2026/4/9
 **/

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * 简化版线程池（固定核心线程 + 阻塞队列 + 拒绝策略）
 */
public class MyThreadPool {
    // 任务队列
    private final BlockingQueue<Runnable> taskQueue;
    // 线程集合
    private final Queue<Thread> threads = new ArrayDeque<>();
    // 核心线程数
    private final int corePoolSize;
    // 拒绝策略：队列满了直接抛异常
    private final RejectPolicy rejectPolicy;

    // 拒绝策略接口
    @FunctionalInterface
    public interface RejectPolicy {
        void reject(Runnable task, MyThreadPool pool);
    }

    // 构造方法
    public MyThreadPool(int corePoolSize, int queueCapacity) {
        this.corePoolSize = corePoolSize;
        this.taskQueue = new LinkedBlockingQueue<>(queueCapacity);
        // 默认拒绝策略：抛异常
        this.rejectPolicy = (task, pool) -> {
            throw new RuntimeException("队列已满，无法提交任务：" + task);
        };
    }

    // 提交任务
    public void execute(Runnable task) {
        // 线程数 < 核心线程：创建新线程
        if (threads.size() < corePoolSize) {
            Thread thread = new Thread(() -> {
                // 线程一直从队列取任务执行
                while (true) {
                    try {
                        // 阻塞等待任务
                        Runnable runnable = taskQueue.take();
                        runnable.run();
                    } catch (InterruptedException e) {
                        break;
                    }
                }
            });
            threads.add(thread);
            thread.start();
        }

        // 尝试加入队列，失败则拒绝
        if (!taskQueue.offer(task)) {
            rejectPolicy.reject(task, this);
        }
    }

    // 关闭线程池
    public void shutdown() {
        for (Thread thread : threads) {
            thread.interrupt();
        }
    }
}
