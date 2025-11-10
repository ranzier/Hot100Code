package LeetCodeHot100;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
按照国际象棋的规则，皇后可以攻击与之处在同一行或同一列或同一斜线上的棋子。

n 皇后问题 研究的是如何将 n 个皇后放置在 n×n 的棋盘上，并且使皇后彼此之间不能相互攻击。

给你一个整数 n ，返回所有不同的 n 皇后问题 的解决方案。
每一种解法包含一个不同的 n 皇后问题 的棋子放置方案，该方案中 'Q' 和 '.' 分别代表了皇后和空位。

```java
输入：n = 4
输出：[[".Q..","...Q","Q...","..Q."],["..Q.","Q...","...Q",".Q.."]]
解释：如上图所示，4 皇后问题存在两个不同的解法。
```
 */
public class Solution062 {
    private List<List<String>> ans = new ArrayList<>(); // 存储所有可能的 N 皇后解法

    public List<List<String>> solveNQueens(int n) {
        char[][] chess = new char[n][n]; // 创建 n × n 的棋盘
        // 初始化棋盘，所有位置填充为 '.'（表示空位）
        for (char[] c : chess)
            Arrays.fill(c, '.');
        dfs(0, n, chess); // 递归回溯从第 0 行开始
        return ans;
    }

    private void dfs(int row, int n, char[][] chess) {
        // 终止条件：所有行都已经放置了皇后
        if (row == n) {
            List<String> list = new ArrayList<>();
            for (char[] c : chess)  // 将当前棋盘的每一行转换为字符串
                list.add(String.copyValueOf(c));
            ans.add(list);  // 将这一种可行解加入结果集
            return;
        }

        // 在当前行的每一列尝试放置皇后
        for (int col = 0; col < n; col++) {
            if (isValid(row, col, n, chess)) { // 检查当前位置是否可以放置皇后
                chess[row][col] = 'Q';  // 放置皇后
                dfs(row + 1, n, chess);  // 递归放置下一行的皇后
                chess[row][col] = '.';  // 回溯：撤销放置，尝试下一列
            }
        }
    }

    private boolean isValid(int row, int col, int n, char[][] chess) {
        // 1. 检查当前列是否已有皇后
        for (int i = 0; i < row; i++)
            if (chess[i][col] == 'Q')
                return false;

        // 2. 检查左上方 45° 斜线是否已有皇后
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--)
            if (chess[i][j] == 'Q')
                return false;

        // 3. 检查右上方 135° 斜线是否已有皇后
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++)
            if (chess[i][j] == 'Q')
                return false;

        // 如果当前位置符合规则，则返回 true
        return true;
    }
}
