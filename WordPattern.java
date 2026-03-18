import java.util.*;

public class WordPattern {

    public boolean wordPattern(String pattern, String s) {

        String[] words = s.split(" ");

        if (pattern.length() != words.length) {

            return false;

        }

        Map<Character, String> map = new HashMap<>();

        Set<String> set = new HashSet<>();

        for (int i = 0; i < pattern.length(); i++) {

            char c = pattern.charAt(i);

            String word = words[i];

            if (map.containsKey(c)) {

                if (!map.get(c).equals(word)) {

                    return false;

                }

            } else {

                if (set.contains(word)) {

                    return false;

                }

                map.put(c, word);

                set.add(word);

            }

        }

        return true;

    }

    public static void main(String[] args) {

        WordPattern wp = new WordPattern();

        System.out.println(wp.wordPattern("abba", "dog cat cat dog")); // true

        System.out.println(wp.wordPattern("abba", "dog cat cat fish")); // false

    }

}