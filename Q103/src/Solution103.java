/*
整数拆分

给定一个正整数 n ，将其拆分为 k 个 正整数 的和（ k >= 2 ），并使这些整数的乘积最大化。

返回 你可以获得的最大乘积 。
 */
public class Solution103 {
    public static void main(String[] args) {
        System.out.println(integerBreak(58));
    }

    public static int integerBreak(int n) {
        //dp[i]代表i可以拆分的最大乘积
        int[] dp = new int[n+1];

        //初始化
        dp[0] = 0;
        dp[1] = 0;
        dp[2]=1;

        //dp[i] = Math.max(dp[i],j*(i-j),j*dp[i-j]);
        for(int i = 3; i <= n; i++)
            for(int j=1;j<=i/2;j++){
                dp[i]=Math.max(Math.max(j*(i-j),j*dp[i-j]),dp[i]);
            }

        return dp[n];
    }
}
