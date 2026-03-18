import java.util.*;

public class LongestSubstring {

    public int lengthOfLongestSubstring(String s) {

        Map<Character, Integer> map = new HashMap<>();

        int max = 0;

        int left = 0;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);

            if (map.containsKey(c)) {

                left = Math.max(left, map.get(c) + 1);

            }

            map.put(c, right);

            max = Math.max(max, right - left + 1);

        }

        return max;

    }

    public static void main(String[] args) {

        LongestSubstring ls = new LongestSubstring();

        System.out.println(ls.lengthOfLongestSubstring("abcabcbb")); // 3

        System.out.println(ls.lengthOfLongestSubstring("bbbbb")); // 1

    }

}