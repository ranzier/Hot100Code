package LeetCodeHot100;
/*
在给定的 m x n 网格 grid 中，每个单元格可以有以下三个值之一：
* 值 0 代表空单元格；
* 值 1 代表新鲜橘子；
* 值 2 代表腐烂的橘子。
每分钟，腐烂的橘子 周围 4 个方向上相邻 的新鲜橘子都会腐烂。
返回 直到单元格中没有新鲜橘子为止所必须经过的最小分钟数。如果不可能，返回 -1 。

```java
输入：grid = [[2,1,1],[1,1,0],[0,1,1]]
输出：4
```
 */
public class Solution052 {
    public static void main(String[] args) {
        int[][] grid = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        System.out.println(orangesRotting(grid));
    }

    public static int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int time = 0;  // 记录腐烂传播所需的分钟数

        // -2 表示空位，-1 表示新鲜橘子，0 表示腐烂橘子
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) grid[i][j] = -2;
                if (grid[i][j] == 1) grid[i][j] = -1;
                if (grid[i][j] == 2) grid[i][j] = 0;
            }
        }

        // 模拟腐烂过程
        while (true) {
            boolean finished = true;
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (grid[i][j] == time) {
                        // 当前腐烂的橘子，尝试感染四个方向的新鲜橘子
                        if (i - 1 >= 0 && grid[i - 1][j] == -1) {
                            grid[i - 1][j] = time + 1;
                            finished = false;
                        }
                        if (j - 1 >= 0 && grid[i][j - 1] == -1) {
                            grid[i][j - 1] = time + 1;
                            finished = false;
                        }
                        if (i + 1 < m && grid[i + 1][j] == -1) {
                            grid[i + 1][j] = time + 1;
                            finished = false;
                        }
                        if (j + 1 < n && grid[i][j + 1] == -1) {
                            grid[i][j + 1] = time + 1;
                            finished = false;
                        }
                    }
                }
            }
            if (finished) break;  // 如果没有橘子被感染，结束循环
            else time++;
        }

        // 遍历网格，如果仍然存在未腐烂的橘子，返回 -1
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (grid[i][j] == -1)
                    return -1;

        return time;
    }
}
