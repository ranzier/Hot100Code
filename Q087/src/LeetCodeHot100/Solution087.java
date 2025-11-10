package LeetCodeHot100;
/*
给你一个整数数组 nums ，找到其中最长严格递增子序列的长度。

子序列 是由数组派生而来的序列，删除（或不删除）数组中的元素而不改变其余元素的顺序。例如，[3,6,2,7] 是数组 [0,3,1,6,2,2,7] 的子序列。

```java
输入：nums = [10,9,2,5,3,7,101,18]
输出：4
解释：最长递增子序列是 [2,3,7,101]，因此长度为 4 。
```
 */
public class Solution087 {
    public static void main(String[] args) {
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println(lengthOfLIS(nums));
    }

    public static int lengthOfLIS(int[] nums) {
        // dp[i] 表示以 nums[i] 结尾的最长递增子序列的长度
        int[] dp = new int[nums.length];
        int res = 1; // 记录最长递增子序列的长度，至少为 1

        // 初始化 dp 数组，每个元素单独作为子序列时长度为 1
        for (int i = 0; i < nums.length; i++) {
            dp[i] = 1;
        }

        // 遍历数组，计算每个以 nums[i] 结尾的最长递增子序列
        for (int i = 1; i < nums.length; i++) {
            // 遍历 i 之前的元素 nums[j]，找到比 nums[i] 小的元素
            for (int j = 0; j < i; j++) {
                // 如果 nums[i] > nums[j]，说明可以接在 nums[j] 之后形成递增子序列
                if (nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            // 更新全局最长递增子序列的长度
            res = Math.max(res, dp[i]);
        }

        return res;
    }

}
