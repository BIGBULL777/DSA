package org.dsa;

public class NumberOf1Bites {
    public static int hammingWeight(int n) {
        int ans = 0;
        while (n != 0) {
            System.out.println(n);
            boolean isValidBit = (n & 1) == 1;
            System.out.println(isValidBit);
            if (isValidBit) {
                ans++;
                System.out.println( "ans : " + ans);
            }
            n = n >> 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        hammingWeight(128);
    }
}
