import java.util.*;

public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {

            if (!set.add(num)) {

                return true;

            }

        }

        return false;

    }

    public static void main(String[] args) {

        ContainsDuplicate cd = new ContainsDuplicate();

        System.out.println(cd.containsDuplicate(new int[]{1, 2, 3, 1})); // true

        System.out.println(cd.containsDuplicate(new int[]{1, 2, 3, 4})); // false

    }

}