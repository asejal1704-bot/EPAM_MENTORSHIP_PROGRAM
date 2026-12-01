
package DSA;

import java.util.*;

public class LeetCode_Q907 {

    public static int sumSubarrayMins(int[] arr) {

        int n = arr.length;
        long mod = 1000000007;
        long sum = 0;

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {

            while (!stack.isEmpty() &&
                   (i == n || arr[stack.peek()] > arr[i])) {

                int mid = stack.pop();

                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;

                long count = (long)(mid - left) * (right - mid);

                sum = (sum + (arr[mid] * count) % mod) % mod;
            }

            if (i < n) {
                stack.push(i);
            }
        }

        return (int) sum;
    }

    public static void main(String[] args) {

        int[] arr = {3, 1, 2, 4};

        System.out.println(sumSubarrayMins(arr));
    }
}
