package org.dsa;

import java.util.HashMap;

public class LRUCache {
    class Node {

        int key;
        int value;

        Node next;
        Node prev;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    int capacity;

    HashMap<Integer, Node> map = new HashMap<>();

    Node head = new Node(-1, -1);
    Node tail = new Node(-1, -1);

    public LRUCache(int capacity) {

        this.capacity = capacity;

        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node cur = map.get(key);

        remove(cur);
        insertAtHead(cur);

        return cur.value;
    }

    public void put(int key, int value) {

        if (map.containsKey(key)) {

            Node cur = map.get(key);

            cur.value = value;

            remove(cur);
            insertAtHead(cur);

            return;
        }

        // Evict least recently used node
        if (map.size() == capacity) {

            Node lru = tail.prev;

            remove(lru);

            map.remove(lru.key);
        }

        Node node = new Node(key, value);

        map.put(key, node);

        insertAtHead(node);
    }

    private void remove(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAtHead(Node node) {

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }
}
