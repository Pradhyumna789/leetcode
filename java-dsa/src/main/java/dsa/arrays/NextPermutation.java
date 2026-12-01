package dsa.arrays;

public class NextPermutation {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int ind = -1;

        for(int i = n - 2; i >= 0; i--) {
            if(nums[i] < nums[i + 1]) {
                ind = i;
                break;
            }
        }

        if(ind == -1) {
            reverse(nums, 0, n - 1);
            return;
        }

        for(int i = n - 1; i >= 0; i--) {
            if(nums[i] > nums[ind]) {
                swap(nums, ind, i);
                break;
            }
        }

        reverse(nums, ind + 1, n - 1);
        return;
    }

    public static void reverse(int[] nums, int start, int end) {
        while(start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }

    public static void swap(int[] nums, int ind, int i) {
        int temp = nums[ind];
        nums[ind] = nums[i];
        nums[i] = temp;
    }
}
