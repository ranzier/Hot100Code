package LeetCodeHot100;

import java.util.HashMap;
/*
请你设计并实现一个满足  LRU (最近最少使用) 缓存 约束的数据结构。
实现 LRUCache 类：
LRUCache(int capacity) 以 正整数 作为容量 capacity 初始化 LRU 缓存
int get(int key) 如果关键字 key 存在于缓存中，则返回关键字的值，否则返回 -1 。
void put(int key, int value) 如果关键字 key 已经存在，则变更其数据值 value ；如果不存在，则向缓存中插入该组 key-value 。如果插入操作导致关键字数量超过 capacity ，则应该 逐出 最久未使用的关键字。
函数 get 和 put 必须以 O(1) 的平均时间复杂度运行。

 */
public class LRUCache {
    //哈希表保存结点的键和值
    HashMap<Integer, Node> map = new HashMap<>();
    int capacity;
    //创建一个虚头结点和尾结点
    Node head, tail;

    //使用双向链表模拟缓存队列
    class Node {
        int key, value;
        Node next, prev;

        Node() {
        }

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    //构造方法初始化
    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);

        head.next = tail;
        tail.prev = head;
    }

    //使用缓存中的key，更新缓存队列
    public int get(int key) {
        //如果不存在，返回-1
        if (!map.containsKey(key))
            return -1;

        //存在，将缓存中的当前结点移动到队头的后面，并删除当前位置的当前结点
        Node cur = map.get(key);
        removeNode(cur);
        moveToHead(cur);

        return cur.value;
    }

    //添加缓存中的结点
    public void put(int key, int value) {
        //已经存在了当前的key，删除原本的结点和哈希表中的key
        if (map.containsKey(key)) {
            Node olddNode = map.get(key);
            removeNode(olddNode);
            map.remove(key);
        }

        //在哈希表和缓存队列中添加当前结点
        Node newNode = new Node(key, value);
        map.put(key, newNode);
        moveToHead(newNode);

        //如果哈希表中的结点大于容量，删除队尾的缓存结点和哈希表中的队尾结点元素
        if (map.size() > capacity) {
            Node lastNode = tail.prev;
            if (lastNode != head) {
                removeNode(lastNode);
                map.remove(lastNode.key);
            }
        }
    }

    //删除当前结点
    public void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    //将当前结点添加到头结点的后面
    public void moveToHead(Node node) {
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }
}
