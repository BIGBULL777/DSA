package org.dsa;

public class longestOnesSubArray {
    public int longestOnesSubArray(int[] arr, int k) {
        int maxLen = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int zeroCount = 0;

            for  (int j = 1 ; j < n; j++) {
                if (arr[j] == 0) {zeroCount ++;}
                if (zeroCount > k) { break;}
                maxLen = Math.max(maxLen, j - i + 1);
            }

        }
        return maxLen;
    }
    public int longestOnesSubArray2(int[] arr, int k) {
        //The key fact is that you have to find the longest subArray that has atmost k 0's.
        int maxLen = 0;
        int l = 0;

        int zeroCount = 0;
        //start a sliding window to find the desired subArray i.e (max subarray with atmost k 0')
        if (k >= arr.length) return arr.length;
        for (int r = 0; r < arr.length; r++) {

            if (arr[r] == 0) {zeroCount ++;}
            while (zeroCount > k) {
                if (arr[l] == 0) {zeroCount --;}
                l++;
            }
            maxLen = Math.max(maxLen, r - l + 1);

        }
        return maxLen;

    }

    public static void main(String[] args) {
        longestOnesSubArray obj = new longestOnesSubArray();
        int[] arr = new int[]{0, 0, 0, 1};
        System.out.println(obj.longestOnesSubArray(arr, 4));
    }
}
