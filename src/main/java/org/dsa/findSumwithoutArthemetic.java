package org.dsa;

public class findSumwithoutArthemetic {
    public int getSum(int a, int b) {
        while (b != 0) {
            int sum = a ^ b;
            int carry = (a & b) << 1;
            a = sum;
            b = carry;
        }
        return a;
    }

    public static void main(String[] args) {
        findSumwithoutArthemetic obj = new findSumwithoutArthemetic();
        System.out.println(obj.getSum(1, 2));
    }
}
