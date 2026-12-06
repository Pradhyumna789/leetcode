package dsa.hashing;
import java.util.*;

public class LongestConsecutiveSequence {
    public int longestConsecutive(int[] nums) {
        // Store each value once so that duplicates do not affect the result.
        Set<Integer> store = new HashSet<>();
        int res = 0;

        for(int num : nums) {
            store.add(num);
        }

        for(int num : store) {
            // Process only the start of a consecutive sequence.
            if(!store.contains(num - 1)) {
                int length = 1;
                while(store.contains(num + length)) {
                    length++;
                }

                // Track the longest sequence found.
                res = Math.max(res, length);
            }
        }

        return res;
    }

    public static void main(String[] args) {
        runTest("Empty array", new int[] {}, 0);
        runTest("Unsorted sequence", new int[] {100, 4, 200, 1, 3, 2}, 4);
        runTest("Duplicate values", new int[] {0, 3, 7, 2, 5, 8, 4, 6, 0, 1}, 9);
        runTest("Negative and positive values", new int[] {-2, -1, 0, 1, 2, 10}, 5);
        runTest("Single element", new int[] {42}, 1);
    }

    private static void runTest(String name, int[] input, int expected) {
        LongestConsecutiveSequence longestSequence = new LongestConsecutiveSequence();
        int actual = longestSequence.longestConsecutive(input);

        if (actual != expected) {
            throw new AssertionError(name + " failed: expected " + expected + ", got " + actual);
        }

        System.out.println(name + " passed: " + actual);
    }
}
