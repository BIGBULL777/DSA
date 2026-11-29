package org.dsa;

import java.util.HashSet;

public class LongestSubStringWithOutRepeatingCharacters {

    public int lengthOfLongestSubstring(String s) {
        int left = 0;

        int maxSubString = 0;

        HashSet<Character> charactersInString = new HashSet<>();
        charactersInString.add(s.charAt(0));
        for (int right = 1; right < s.length(); right++) {
            if (charactersInString.contains(s.charAt(right))) {
                left ++;
                continue;
            }
            charactersInString.add(s.charAt(right));
            maxSubString = Math.max(maxSubString, right - left + 1);
        }
        return maxSubString;
    }
    public int lengthOfLongestSubstring2(String s) {

        int left = 0;

        int maxSubString = 0;

        HashSet<Character> charactersInString = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            while (charactersInString.contains(s.charAt(right))) {

                charactersInString.remove(s.charAt(left));

                left++;
            }

            charactersInString.add(s.charAt(right));

            maxSubString = Math.max(maxSubString, right - left + 1);
        }

        return maxSubString;
    }
}
