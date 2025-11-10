package LeetCodeHot100;

import java.util.Arrays;

/*
给定一个整数数组 nums，将数组中的元素向右轮转 k 个位置，其中 k 是非负数。

```java
输入: nums = [1,2,3,4,5,6,7], k = 3
输出: [5,6,7,1,2,3,4]
解释:
向右轮转 1 步: [7,1,2,3,4,5,6]
向右轮转 2 步: [6,7,1,2,3,4,5]
向右轮转 3 步: [5,6,7,1,2,3,4]
```
 */
public class Solution015 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        rotate(nums, k);
        for (int i = 0; i < nums.length; i++)
            System.out.print(nums[i] + " ");
    }

    public static void rotate(int[] nums, int k) {
        if (nums.length == 1 || k == 0)
            return;

        int[] temp = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            temp[(i + k) % nums.length] = nums[i];
        }
        // 复制回原数组
        System.arraycopy(temp, 0, nums, 0, nums.length);
    }


    public static void rotate2(int[] nums, int k) {
        int n = nums.length;
        k = k % n; // 避免 k 超过数组长度

        reverse(nums, 0, n - 1);    // 翻转整个数组
        reverse(nums, 0, k - 1);    // 翻转前 k 个元素
        reverse(nums, k, n - 1);    // 翻转剩下的元素
    }

    public static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
}