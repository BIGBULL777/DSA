package org.dsa;

public class NearestEleInArray {
    public int minimumIndex(int[] capacity, int itemSize) {
        int minIndex = 0;
        int minModulo = Integer.MAX_VALUE;
        for (int i = 0; i < capacity.length; i++) {
            System.out.println("index " + i + " " + capacity[i] + " " + itemSize);
            if (capacity[i] >= itemSize && (minModulo > (capacity[i] - itemSize))) {
                System.out.println("Inside If Block");
                System.out.println(capacity[i] % itemSize);
                minModulo = capacity[i] - itemSize;
                minIndex = i;
            }
        }
        return minIndex;
    }
    public static void main(String[] args) {
        NearestEleInArray obj = new NearestEleInArray();
        System.out.println(obj.minimumIndex(new int[]{1,5,3,7}, 3));
    }
}
