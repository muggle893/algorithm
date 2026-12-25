package bintree;

import java.util.HashMap;
import java.util.Map;

class LRUCache {
    static class Node {
        int key;
        int value;
        Node next;
        Node prev;
    }
    Node head;
    Node tail;
    int capacity;
    int size;
    Map<Integer, Node> map;
    public LRUCache(int capacity) {
        size = 0;
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.prev = head;
    }

    public void removeNode(Node node) {
        node.next.prev = node.prev;
        node.prev.next = node.next;
        node.next = null;
        node.prev = null;
    }

    public void insertAfterHead(Node node) {
        node.next = head.next;
        head.next.prev = node;
        node.prev = head;
        head.next = node;
    }

    public int get(int key) {
        // 从map得到对应的节点的value，如果找不到则返回-1
        if (!map.containsKey(key)) {
            return -1;
        }
        // 把最近使用的key-val放到链表头
        // 先删除Node，然后再把节点添加到头节点之后
        Node node = map.get(key);
        removeNode(node);
        insertAfterHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        // 1 判断key是否存在
        // 不存的时候，创建Node，然后放到map中
        // 存在的时候，更新已经存在的node的value
        Node node;
        if (map.containsKey(key)) {
            node = map.get(key);
            node.value = value;
            removeNode(node);
            insertAfterHead(node);
        } else {
            node = new Node();
            node.key = key;
            node.value = value;
            map.put(key, node);
            //  判断链表的容量是不是已经满了, 容量满的话要删除最久未使用的那个节点
            //      否则直接插入到头节点之后就行了
            if (size == capacity) {
                // 淘汰最后一个节点
                map.remove(tail.prev.key);
                removeNode(tail.prev);
            } else {
                size++;
            }
            // 把新的节点插入到头节点之后
            insertAfterHead(node);
        }
    }
}

public class LRU缓存{
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);

        System.out.println(cache.get(1)); // 1

        cache.put(3, 3); // 淘汰 key = 2

        System.out.println(cache.get(2)); // -1

        cache.put(4, 4); // 淘汰 key = 1

        System.out.println(cache.get(1)); // -1
        System.out.println(cache.get(3)); // 3
        System.out.println(cache.get(4)); // 4
    }
}
