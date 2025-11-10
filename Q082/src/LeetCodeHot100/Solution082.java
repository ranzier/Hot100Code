package LeetCodeHot100;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
给定一个非负整数 numRows，生成「杨辉三角」的前 numRows 行。
在「杨辉三角」中，每个数是它左上方和右上方的数的和。

```java
输入: numRows = 5
输出: [[1],[1,1],[1,2,1],[1,3,3,1],[1,4,6,4,1]]
```
 */
public class Solution082 {
    public static void main(String[] args) {

    }

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        int[][] dp = new int[numRows][numRows];

        // 初始化第一行
        dp[0][0] = 1;
        List<Integer> first = new ArrayList<>();
        first.add(1);
        res.add(first);

        for (int i = 1; i < numRows; i++) {
            List<Integer> temp = new ArrayList<>();
            dp[i][0] = 1;
            temp.add(dp[i][0]);

            for (int j = 1; j < i; j++) {
                dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j]; //递推公式
                temp.add(dp[i][j]);
            }

            dp[i][i] = 1;  // 右边界元素也是1
            temp.add(dp[i][i]);

            res.add(temp);
        }
        return res;
    }

}
