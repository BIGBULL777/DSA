package org.dsa;

import lombok.AllArgsConstructor;
import java.util.*;

public class RearrangeStringKDistanceApart {

    @AllArgsConstructor
    public static class QueueData {
        char element;
        int indexBeingUsedAt;
        int remainingFrequency;
    }

    public String solve(String s, int k) {

        if (k <= 1) return s;

        // Build frequency map
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i),
                    map.getOrDefault(s.charAt(i), 0) + 1);
        }

        // Define max heap
        PriorityQueue<QueueData> maxHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(
                        b.remainingFrequency, a.remainingFrequency
                )
        );

        // Populate max heap
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            maxHeap.offer(new QueueData(
                    entry.getKey(), -1, entry.getValue()
            ));
        }

        Queue<QueueData> queue = new ArrayDeque<>();

        StringBuilder output = new StringBuilder();

        int index = 0;

        while (!maxHeap.isEmpty()) {

            // Extract highest frequency element
            QueueData cur = maxHeap.poll();

            output.append(cur.element);

            cur.indexBeingUsedAt = index++;
            cur.remainingFrequency--;

            // Insert into cooldown queue
            queue.offer(cur);

            // Once the wait distance k is met
            if (queue.size() == k) {

                QueueData front = queue.poll();

                if (front.remainingFrequency > 0) {
                    maxHeap.offer(front);
                }
            }
        }

        return output.length() == s.length()
                ? output.toString() : "";
    }
}