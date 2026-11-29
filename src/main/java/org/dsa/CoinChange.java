package org.dsa;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

public class CoinChange {

    public int coinChange(int[] coins, int amount) {
        if (amount == 0) {return 0;}
        //Start with amount as base node of the tree.
        //start a BFS with the base node to reach 0 node.

        //define a queue for BFS
        Queue<Integer> q = new LinkedList<>();

        //add a visited array to avoid re traversal of same node
        int operations = 0;

        boolean [] visited = new boolean[amount + 1];

        q.add(amount);

        visited[amount] = true;
        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int cur = q.poll();
                if (cur == 0) {
                    return operations;
                }
                for (int coin : coins) {
                    int next = cur - coin;
                    if (next >= 0 && !visited[next]) {
                        q.add(next);
                        visited[next] = true;
                    }
                }
            }
            operations++;
        }
        return -1;
    }
    public int coinChange2(int[] coins, int amount) {

        Queue<Integer> queue = new ArrayDeque<>();

        boolean[] visited = new boolean[amount + 1];

        queue.offer(amount);
        visited[amount] = true;

        int operations = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                int current = queue.poll();

                if (current == 0) {
                    return operations;
                }

                for (int coin : coins) {

                    int next = current - coin;

                    if (next >= 0 && !visited[next]) {

                        queue.offer(next);

                        visited[next] = true;
                    }
                }
            }

            operations++;
        }

        return -1;
    }
}
