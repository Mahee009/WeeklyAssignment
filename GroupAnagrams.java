import java.util.*;

public class GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {

            char[] chars = str.toCharArray();

            Arrays.sort(chars);

            String key = new String(chars);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);

        }

        return new ArrayList<>(map.values());

    }

    public static void main(String[] args) {

        GroupAnagrams ga = new GroupAnagrams();

        List<List<String>> result = ga.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"});

        System.out.println(result);

        // Output: [[eat, tea, ate], [tan, nat], [bat]]

    }

}