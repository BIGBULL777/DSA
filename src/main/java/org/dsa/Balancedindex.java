package org.dsa;

import java.util.Arrays;

public class Balancedindex {
    public int smallestBalancedIndex(int[] nums) {
        int n = nums.length;
        if (n == 0) return -1;
        if (n == 1) return -1;

        long[] prefixSum = new long[n];
        long[] suffixProducts = new long[n];

        prefixSum[0] = 0;
        suffixProducts[n - 1] = 1;

        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i - 1];
        }

        for (int i = n - 2; i >= 0; i--) {
            suffixProducts[i] = suffixProducts[i + 1] * nums[i + 1];
        }

        for (int i = 0; i < n; i++) {
            if (prefixSum[i] == suffixProducts[i]) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        Balancedindex obj = new Balancedindex();
        System.out.println("Smallest Balanced Index: " + obj.smallestBalancedIndex(new int[]{2, 8, 2, 2, 5}));
    }
}