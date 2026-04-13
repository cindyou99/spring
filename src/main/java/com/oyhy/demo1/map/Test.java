package com.oyhy.demo1.map;

/**
 * @author ouyanghongyan
 * @description
 * @date 2026/4/9
 **/
public class Test {
    public static void main(String[] args) {
        // 测试 MyHashMap
        MyHashMap<String, Integer> map = new MyHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        System.out.println("map.get(\"A\") = " + map.get("A"));
        map.remove("A");
        System.out.println("map.size() = " + map.size());

        System.out.println("--------------------------");

        // 测试 MyThreadPool
        MyThreadPool pool = new MyThreadPool(2,5 );
        for (int i = 1; i <= 10; i++) {
            int taskNum = i;
            try {
                pool.execute(() -> {
                    System.out.println(Thread.currentThread().getName() + " 执行任务：" + taskNum);
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                });
                System.out.println("任务 " + taskNum + " 提交成功");
            } catch (Exception e) {
                System.out.println("任务 " + taskNum + " 被拒绝：" + e.getMessage());
            }
        }
        pool.shutdown();
    }
}
