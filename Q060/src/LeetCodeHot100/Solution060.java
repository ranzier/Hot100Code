package LeetCodeHot100;
/*
给定一个 m x n 二维字符网格 board 和一个字符串单词 word 。如果 word 存在于网格中，返回 true ；否则，返回 false 。

单词必须按照字母顺序，通过相邻的单元格内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母不允许被重复使用。

```java
输入：board = [["A","B","C","E"],["S","F","C","S"],["A","D","E","E"]], word = "ABCCED"
输出：true
```
 */
public class Solution060 {

    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (isExist(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isExist(char[][] board, String word, int row, int col, int num) {
        // 递归终止条件：找到完整单词
        if (num == word.length()) return true;

        // 边界检查：是否超出范围
        if (row < 0 || col < 0 || row >= board.length || col >= board[0].length) return false;

        // 检查当前字符是否匹配
        if (board[row][col] != word.charAt(num)) return false;

        // 进行回溯：先标记该点为已访问
        char temp = board[row][col];
        board[row][col] = '#'; // 标记已访问，防止重复使用

        // 尝试向四个方向寻找下一个字符
        boolean found = isExist(board, word, row + 1, col, num + 1) ||
                isExist(board, word, row - 1, col, num + 1) ||
                isExist(board, word, row, col + 1, num + 1) ||
                isExist(board, word, row, col - 1, num + 1);

        // 恢复原来的字符
        board[row][col] = temp;

        return found;
    }

}
