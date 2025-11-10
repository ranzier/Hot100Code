/*
不同的二叉搜索树

给你一个整数 n ，求恰由 n 个节点组成且节点值从 1 到 n 互不相同的 二叉搜索树 有多少种？返回满足题意的二叉搜索树的种数
 */

public class Solution104 {
    public static void main(String[] args) {
        System.out.println(numTrees(3));
    }

    public static int numTrees(int n) {
        //dp[i]：由i个结点组成的二叉树的种类
        int[] dp =new int[n+1];

        //初始化
        dp[0]=1;
        dp[1]=1;

        //dp[i]=dp[0]*dp[i-1]+dp[1]*dp[i-2]+...+dp[i]*dp[0]
        for(int i=2;i<=n;i++)
            for(int j=0;j<i;j++){
                dp[i]+=dp[j]*dp[i-j-1];
            }

        return dp[n];
    }
}
