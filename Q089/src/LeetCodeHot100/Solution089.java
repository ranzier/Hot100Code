package LeetCodeHot100;

import java.util.Arrays;

/*
给你一个 只包含正整数 的 非空 数组 nums 。请你判断是否可以将这个数组分割成两个子集，使得两个子集的元素和相等。

```java
输入：nums = [1,5,11,5]
输出：true
解释：数组可以分割成 [1, 5, 5] 和 [11] 。
```
 */
public class Solution089 {
    public static void main(String[] args) {
        int[] nums = {1, 5, 11, 5};
        System.out.println(canPartition1(nums));
    }

    public static boolean canPartition(int[] nums) {
        int sum = 0;
        // 计算数组的总和,如果总和为奇数，无法分割成两个和相等的子集,目标是凑够总和/2
        for (int num : nums) {
            sum += num;
        }
        if (sum % 2 != 0) {
            return false;
        }
        int target = sum / 2;

        // dp[i][j] 表示是否可以从前 i 个数中选出若干个数，使其和为 j
        boolean[][] dp = new boolean[nums.length + 1][target + 1];

        // 初始化：当 j=0 时，即不选任何数，总和可以为 0
        dp[0][0] = true;

        for (int i = 1; i <= nums.length; i++) {
            for (int j = 0; j <= target; j++) {
                // 继承上一个状态：不选当前数时，是否能凑出 j
                dp[i][j] = dp[i - 1][j];

                // 选当前数：如果 j >= nums[i-1]，则可以尝试选它
                if (j >= nums[i - 1]) {
                    dp[i][j] = dp[i][j] || dp[i - 1][j - nums[i - 1]];
                }

                // 如果已经找到一个子集使其和为 target，提前返回 true
                if (dp[i][target]) return true;
            }
        }
        return false;
    }

    //转换为最小背包问题
    public static boolean canPartition1(int[] nums) {
        int sum = 0;
        // 计算数组的总和,如果总和为奇数，无法分割成两个和相等的子集,目标是凑够总和/2
        for (int num : nums) {
            sum += num;
        }
        if (sum % 2 != 0) {
            return false;
        }
        int target = sum / 2;

        //dp[i][j]代表放入i时，大小为j的容量的最优解; 初始化：默认初始化为0
        int[][] dp = new int[nums.length + 1][target + 1];

        for (int i = 1; i <= nums.length; i++)
            for (int j = 1; j <= target; j++) {
                if (j < nums[i - 1]) {
                    dp[i][j] = dp[i - 1][j];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i - 1][j - nums[i - 1]] + nums[i - 1]);
                }
            }

        return dp[nums.length][target] == target;
    }
}
