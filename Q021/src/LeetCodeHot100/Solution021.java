package LeetCodeHot100;
/*
编写一个高效的算法来搜索 m x n 矩阵 matrix 中的一个目标值 target 。该矩阵具有以下特性：

每行的元素从左到右升序排列。
每列的元素从上到下升序排列。

```java
输入：matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5
输出：true
```
 */
public class Solution021 {
    public static void main(String[] args) {
        int[][] matrix={{1,4,7,11,15},{2,5,8,12,19},{3,6,9,16,22},{10,13,14,17,24},{18,21,23,26,30}};
        int target = 5;
        System.out.println(searchMatrix(matrix,target));
    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        //从矩阵的右上角出发
        int i = 0, j = matrix[0].length - 1;
        while (i < matrix.length && j >= 0) {
            //如果相等返回true
            if (matrix[i][j] == target)
                return true;
                //如果大于target，往左移动
            else if (matrix[i][j] > target)
                j--;
                //如果小于target，往下移动
            else if (matrix[i][j] < target)
                i++;
        }
        return false;
    }
}
