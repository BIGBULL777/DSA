package org.dsa;

import java.util.Comparator;
import java.util.PriorityQueue;

public class mergeKLists {

    public static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }


    public ListNode mergeKListsSolve(ListNode[] lists) {
        //define a dummy node
        ListNode dummyHead = new ListNode(-1);

        //define a min heap that takes the listNode
        PriorityQueue<ListNode> minHeap =
                new PriorityQueue<>(
                        (a, b) -> Integer.compare(a.val, b.val)
                );
        for (ListNode node : lists) {
            if (node != null) {
                minHeap.add(node);
            }
        }
        ListNode cur = dummyHead;
        while (!minHeap.isEmpty()) {
            ListNode node = minHeap.poll();
            cur.next = node;
            cur = cur.next;


            //we only inserted the head node of each of K's , if the nxt element is present we need to add it to heap.
            if (node.next != null) {
                minHeap.add(node.next);
            }
        }
        return dummyHead.next;
    }
}