package com.oyhy.demo1.jvm;

/**
 * @author ouyanghongyan
 * @description
 * @date 2026/4/9
 **/

/**
 * JVM 内存模型 代码示例
 * 对应 5 大区域：程序计数器、虚拟机栈、本地方法栈、堆、方法区
 */
public class JvmMemoryDemo {

    // =================== 方法区（元空间）存储 ==================
    // 1. 类信息（JvmMemoryDemo 类）
    // 2. 静态变量
    public static String staticVar = "我在方法区";

    // 3. 常量（字符串常量池 + 方法区）
    public static final String CONSTANT = "我是常量，在方法区";

    // 4. 方法字节码（add()、main() 都存在方法区）
    public int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        // =================== 程序计数器 ================
        // 记录当前执行到哪一行代码（JVM 自动管理，无对应变量）

        // ==================== 虚拟机栈 (栈内存) ========================
        // 1. 栈帧：main 方法栈帧
        // 2.局部变量表：8 大基本类型 + 引用地址
        int num1 = 10;           // 基本类型 -> 栈上
        int num2 = 20;           // 基本类型 -> 栈上
        JvmMemoryDemo demo;      // 对象引用 -> 栈上

        // =================== 堆内存 ===================
        // new对象 -> 全部存在堆中
        demo = new JvmMemoryDemo();

        // 调用方法 -> 生成新栈帧
        int result = demo.add(num1, num2);

        // ================= 本地方法栈 ==================
        // native 方法（非 Java 实现）-> 本地方法栈
        // 例：Object.hashCode()、Thread.sleep()
        System.out.println("计算结果：" + result);
        System.out.println("静态变量：" + staticVar);
        System.out.println("常量：" + CONSTANT);
    }
}
