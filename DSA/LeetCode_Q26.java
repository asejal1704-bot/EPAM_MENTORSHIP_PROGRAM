package DSA;

import java.util.Arrays;

public class LeetCode_Q26 {

    public static int removeDuplicates(int[] nums) {

        int k = 1;

        for (int i = 1; i < nums.length; i++) {

            if (nums[i] != nums[i - 1]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }

    public static void main(String[] args) {

        int[] nums = {1, 1, 2, 2, 3};

        int result = removeDuplicates(nums);

        System.out.println("Number of unique elements: " + result);

        System.out.println("Updated Array: " +
                Arrays.toString(Arrays.copyOf(nums, result)));
    }
}
