package LeetCodeHot100;
/*
给你一个整数数组 coins ，表示不同面额的硬币；以及一个整数 amount ，表示总金额。

计算并返回可以凑成总金额所需的 最少的硬币个数 。如果没有任何一种硬币组合能组成总金额，返回 -1 。

你可以认为每种硬币的数量是无限的。

```java
输入：coins = [1, 2, 5], amount = 11
输出：3
解释：11 = 5 + 5 + 1
```
 */
public class Solution085 {
    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        System.out.println(coinChange(coins, 11));
    }

    public static int coinChange(int[] coins, int amount) {
        if (amount == 0) return 0;
        int[][] dp = new int[coins.length + 1][amount + 1];

        //没有硬币的时候无法达到总和 非零 的情况，初始化为-1
        for (int i = 1; i <= amount; i++) {
            dp[0][i] = -1;
        }

        for (int i = 1; i <= coins.length; i++) {
            for (int j = 0; j <= amount; j++) {
                // 不选
                dp[i][j] = dp[i - 1][j];
                // 选
                if (j >= coins[i - 1]) {
                    //dp[i][j-coins[i-1]]若为-1，说明选上这枚硬币，则前面的情况就不成立
                    //所以我们只处理 dp[i][j-coins[i-1]]!=-1
                    if (dp[i][j - coins[i - 1]] != -1) {
                        if (dp[i][j] != -1) {
                            dp[i][j] = Math.min(dp[i][j], dp[i][j - coins[i - 1]] + 1);
                        } else {
                            dp[i][j] = dp[i][j - coins[i - 1]] + 1;
                        }
                    }
                }
            }
        }
        return dp[coins.length][amount];
    }
}
