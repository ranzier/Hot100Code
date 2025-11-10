package LeetCodeHot100;
/*
一个机器人位于一个 m x n 网格的左上角 （起始点在下图中标记为 “Start” ）。

机器人每次只能向下或者向右移动一步。机器人试图达到网格的右下角（在下图中标记为 “Finish” ）。

问总共有多少条不同的路径？

```java
输入：m = 3, n = 7
输出：28
```
 */
public class Solution091 {
    public static void main(String[] args) {
        System.out.println(uniquePaths(3,7));
    }

    public static int uniquePaths(int m, int n) {
        //dp[i][j]代表到达第i行第j列的不同路径有多少个
        int[][] dp =new int[m][n];

        //初始化dp
        dp[0][0]=1;
        for(int i=1;i<m;i++)
            dp[i][0]=1;
        for(int i=1;i<n;i++)
            dp[0][i]=1;

        //从左往右，从上到下遍历
        for(int i =1;i<m;i++){
            for(int j =1;j<n;j++){
                //状态转移方程
                dp[i][j]=dp[i-1][j]+dp[i][j-1];
            }
        }

        return dp[m-1][n-1];
    }
}
