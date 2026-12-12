package dsa.arrays;

class SecondLargest {
    public int secondLargest(int[] arr) {
        int max = arr[0];
        int secondMax = Integer.MIN_VALUE;

        for(int i = 1; i < arr.length; i++) {
            if(arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if(arr[i] != max && arr[i] > secondMax) {
                secondMax = arr[i];
            }
        }

        return secondMax;
    }

    public static void main(String[] args) {
        SecondLargest solution = new SecondLargest();

        test(solution, new int[]{12, 35, 1, 10, 34, 1}, 34);
        test(solution, new int[]{10, 5, 10}, 5);
        test(solution, new int[]{-10, -20, -30}, -20);
    }

    private static void test(SecondLargest solution, int[] nums, int expected) {
        int actual = solution.secondLargest(nums);
        boolean passed = actual == expected;

        System.out.println("Input=" + java.util.Arrays.toString(nums));
        System.out.println("Expected=" + expected);
        System.out.println("Actual=" + actual);
        System.out.println(passed ? "PASS" : "FAIL");
        System.out.println();
    }
}

