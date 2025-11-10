package LeetCodeHot100;

import java.util.Arrays;

/*
给你一个整数 n ，返回 和为 n 的完全平方数的最少数量 。

完全平方数 是一个整数，其值等于另一个整数的平方；换句话说，其值等于一个整数自乘的积。例如，1、4、9 和 16 都是完全平方数，而 3 和 11 不是。

```java
输入：n = 12
输出：3
解释：12 = 4 + 4 + 4
```
 */
public class Solution084 {
    public static void main(String[] args) {
        System.out.println(numSquares(12));
    }

    public static int numSquares(int n) {
        // 计算 n 的平方根，最多只需要考虑 1^2, 2^2, ..., maxSqrt^2
        int maxSqrt = (int) Math.sqrt(n);
        int[][] dp = new int[maxSqrt + 1][n + 1];

        // 初始化dp数组
        dp[0][0] = 0; // 凑成 0 需要 0 个数
        for (int i = 0; i <= maxSqrt; i++) {
            for (int j = 0; j <= n; j++) {
                dp[i][j] = Integer.MAX_VALUE; // 设为默认最大值
            }
        }

        // 遍历平方数
        for (int i = 1; i <= maxSqrt; i++) {
            int square = i * i;
            for (int j = 0; j <= n; j++) {
                if (j < square) {
                    dp[i][j] = dp[i - 1][j]; // 不能选当前平方数，则继承上一行
                } else {
                    dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - square] + 1); // 选或者不选
                }
            }
        }

        return dp[maxSqrt][n];
    }
}
