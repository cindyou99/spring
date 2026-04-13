package com.oyhy.demo1.map;

/**
 * @author ouyanghongyan
 * @description
 * @date 2026/4/9
 **/

/**
 * 简化版HashMap（数组 + 链表）
 * @param <K>
 * @param <V>
 */
public class MyHashMap<K, V> {
    // 默认初始容量
    private static final int DEFAULT_CAPACITY = 16;
    // 负载因子
    private static final float DEFAULT_LOAD_FACTOR = 0.75f;
    // 哈希表数组
    private Node<K, V>[] table;
    // 元素数量
    private int size;

    // 节点类：存储 key-value，链表结构
    static class Node<K, V> {
        final int hash;
        final K key;
        V value;
        Node<K, V> next;

        public Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    // 构造方法
    public MyHashMap() {
        table = new Node[DEFAULT_CAPACITY];
        size = 0;
    }

    // 计算索引：hash & (length-1) 等价于 hash % length (性能更高)
    private int indexFor(int hash, int length) {
        return hash & (length - 1);
    }

    // 放值
    public void put(K key, V value) {
        // 扩容判断： 元素数量 > 容量 * 负载因子
        if (size >= table.length * DEFAULT_LOAD_FACTOR) {
            resize();
        }


        int hash = key == null ? 0 : key.hashCode();
        int index = indexFor(hash, table.length);

        // 遍历链表，看key是否存在
        Node<K, V> node = table[index];
        while (node != null) {
            // key 相同：覆盖value
            if (node.hash == hash && (key == node.key || key.equals(node.key))) {
                node.value = value;
                return;
            }
            node = node.next;
        }

        // 头插法加入新节点
        Node<K, V> newNode = new Node<>(hash, key, value, table[index]);
        table[index] = newNode;
        size++;
    }

    // 取值
    public V get(K key) {
        int hash = key == null ? 0 : key.hashCode();
        int index = indexFor(hash, table.length);

        Node<K, V> node = table[index];
        while (node != null) {
            if (node.hash == hash && (key == node.key || key.equals(node.key))) {
                return node.value;
            }
            node = node.next;
        }
        return null;
    }

    // 删除
    public V remove(K key) {
        int hash = key == null ? 0 : key.hashCode();
        int index = indexFor(hash, table.length);

        Node<K, V> prev = null;
        Node<K, V> node = table[index];

        while (node != null) {
            if (node.hash == hash && (key == node.key || key.equals(node.key))) {
                if (prev == null) {
                    table[index] = node.next;
                } else {
                    prev.next = node.next;
                }
                size--;
                return node.value;
            }
            prev = node;
            node = node.next;
        }
        return null;
    }

    // 扩容：2 扩容
    private void resize() {
        int newCapacity = table.length * 2;
        Node<K, V>[] newTable = new Node[newCapacity];

        //重新哈希所有元素
        for (Node<K, V> node : table) {
            while (node != null) {
                Node<K, V> next = node.next;
                int index = indexFor(node.hash, newCapacity);
                node.next = newTable[index];
                newTable[index] = node;
                node = next;
            }
        }
        table = newTable;
    }

    public int size() {
        return size;
    }
}
