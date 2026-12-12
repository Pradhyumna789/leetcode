package dsa.arrays;

public class TrappingRainWater {
    public int trap(int[] height) {
        // A zero-length input contains no bars and therefore traps no water.
        if (height.length == 0) {
            return 0;
        }

        int n = height.length;

        int leftMax = height[0];
        int rightMax = height[n - 1];

        int sum = 0;

        int left = 0;
        int right = n - 1;

        // Move inward from the side with the smaller known maximum.
        while(left < right) {
            if(leftMax < rightMax) {
                sum += leftMax - height[left];
                left++;
                leftMax = Math.max(leftMax, height[left]);
            } else {
                sum += rightMax - height[right];
                right--;
                rightMax = Math.max(rightMax, height[right]);
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        TrappingRainWater solution = new TrappingRainWater();

        int[][] testCases = {
            {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1},
            {4, 2, 0, 3, 2, 5},
            {1, 2, 3, 4, 5},
            {5, 4, 3, 2, 1},
            {3, 0, 1, 3, 0, 5},
            {},
            {1}
        };

        int[] expected = {6, 9, 0, 0, 8, 0, 0};

        for (int i = 0; i < testCases.length; i++) {
            int actual = solution.trap(testCases[i]);
            if (actual != expected[i]) {
                System.out.println("Test case " + (i + 1) + " failed: expected " +
                        expected[i] + ", got " + actual);
                return;
            }
        }

        System.out.println("All test cases passed.");
    }
}
