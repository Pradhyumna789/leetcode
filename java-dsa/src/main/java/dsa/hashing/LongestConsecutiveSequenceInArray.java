package dsa.hashing;
import java.util.*;

public class LongestConsecutiveSequenceInArray {
    public int longestConsecutive(int[] nums) {
        // Store all numbers for O(1) membership checks
        Set<Integer> store = new HashSet<>();
        int res = 0;

        for (int num : nums) {
            store.add(num);
        }

        // Only start counting from the beginning of a sequence
        for (int num : store) {
            if (!store.contains(num - 1)) {
                int length = 1;

                // Count consecutive numbers after the starting number
                while (store.contains(num + length)) {
                    length++;
                }

                res = Math.max(res, length);
            }
        }

        return res;
    }

    public static void main(String[] args) {
        int[][] testCases = {
            {100, 4, 200, 1, 3, 2},
            {0, 3, 7, 2, 5, 4, 6},
            {},
            {1},
            {-3, -2, -1, 1, 2, 3},
            {9, 1, 8, 2, 7, 3, 6, 4, 5},
        };

        int[] expected = {4, 6, 0, 1, 3, 9};

        LongestConsecutiveSequenceInArray solution =
                new LongestConsecutiveSequenceInArray();

        for (int i = 0; i < testCases.length; i++) {
            int actual = solution.longestConsecutive(testCases[i]);

            if (actual != expected[i]) {
                throw new AssertionError(
                        "Test case " + (i + 1) +
                        ": expected " + expected[i] +
                        ", got " + actual
                );
            }

            System.out.println("Test case " + (i + 1) + ": " + actual);
        }
    }
}