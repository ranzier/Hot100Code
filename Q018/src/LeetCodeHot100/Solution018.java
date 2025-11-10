package LeetCodeHot100;

import java.util.HashMap;
import java.util.HashSet;

/*
给定一个 m x n 的矩阵，如果一个元素为 0 ，则将其所在行和列的所有元素都设为 0 。请使用 原地 算法

```java
输入：matrix = [[1,1,1],[1,0,1],[1,1,1]]
输出：[[1,0,1],[0,0,0],[1,0,1]]
```
 */
public class Solution018 {
    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 0, 6}, {7, 8, 9}};
        setZeroes(matrix);

        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[0].length; j++)
                System.out.print(matrix[i][j] + " ");
    }

    public static void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        //创建两个哈希表用来存储为0的行和列值
        HashSet<Integer> setRow = new HashSet<Integer>();
        HashSet<Integer> setColumn = new HashSet<Integer>();

        //遍历矩阵，找到为0的元素的行和列
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 0) {
                    setRow.add(i);
                    setColumn.add(j);
                }
            }

        //将有0的列都置为0
        for (int i = 0; i < m; i++)
            for (Integer j : setColumn)
                matrix[i][j] = 0;

        //将有0的行都置为0
        for (int j = 0; j < n; j++)
            for (Integer i : setRow)
                matrix[i][j] = 0;
    }

    public static void setZeroes2(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        boolean firstRowZero = false, firstColZero = false;

        // 1. 检查第一列是否有 0
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                firstColZero = true;
                break;
            }
        }

        // 2. 检查第一行是否有 0
        for (int j = 0; j < n; j++) {
            if (matrix[0][j] == 0) {
                firstRowZero = true;
                break;
            }
        }

        // 3. 使用第一行和第一列记录需要置 0 的行和列
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;  // 记录该行需要清零
                    matrix[0][j] = 0;  // 记录该列需要清零
                }
            }
        }

        // 4. 置 0（根据第一行和第一列的标记）
        for (int i = 1; i < m; i++) {
            if (matrix[i][0] == 0) {
                for (int j = 1; j < n; j++) {
                    matrix[i][j] = 0;
                }
            }
        }
        for (int j = 1; j < n; j++) {
            if (matrix[0][j] == 0) {
                for (int i = 1; i < m; i++) {
                    matrix[i][j] = 0;
                }
            }
        }

        // 5. 处理第一列
        if (firstColZero) {
            for (int i = 0; i < m; i++) {
                matrix[i][0] = 0;
            }
        }

        // 6. 处理第一行
        if (firstRowZero) {
            for (int j = 0; j < n; j++) {
                matrix[0][j] = 0;
            }
        }
    }

}
