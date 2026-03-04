package org.dsa;

import java.util.HashSet;

public class duplicateElements {
    public boolean containsDuplicate(int[] arr) {
        if (arr == null || arr.length == 0) {
            return false;
        }
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (set.contains(arr[i])) {
                return true;
            }
        }
        return false;
    }
}
