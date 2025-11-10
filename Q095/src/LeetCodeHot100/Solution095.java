package LeetCodeHot100;
/*
给你两个单词 word1 和 word2， 请返回将 word1 转换成 word2 所使用的最少操作数  。

你可以对一个单词进行如下三种操作：
* 插入一个字符
* 删除一个字符
* 替换一个字符

```java
输入：word1 = "horse", word2 = "ros"
输出：3
解释：
horse -> rorse (将 'h' 替换为 'r')
rorse -> rose (删除 'r')
rose -> ros (删除 'e')
```
 */
public class Solution095 {
    public static void main(String[] args) {
        String word1 = "horse", word2 = "ros";
        System.out.println(minDistance(word1, word2));
    }

    public static int minDistance(String word1, String word2) {
        // dp[i][j] 表示将 word1 的前 i 个字符转换为 word2 的前 j 个字符所需的最小操作数
        int[][] dp = new int[word1.length() + 1][word2.length() + 1];

        // 初始化 dp 数组
        // 当 word2 为空时，word1 需要删除 i 个字符才能变成 word2
        for (int i = 0; i <= word1.length(); i++)
            dp[i][0] = i;
        // 当 word1 为空时，word2 需要插入 i 个字符才能变成 word1
        for (int i = 0; i <= word2.length(); i++)
            dp[0][i] = i;

        // 从左到右，从上到下遍历
        for (int i = 1; i <= word1.length(); i++) {
            for (int j = 1; j <= word2.length(); j++) {
                // 如果当前字符相等，则不需要额外操作，继承前一个状态
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 三种操作：
                    // 1. 替换（dp[i - 1][j - 1] + 1）
                    // 2. 删除 word1 的字符（dp[i - 1][j] + 1）
                    // 3. 插入 word2 的字符（dp[i][j - 1] + 1）
                    dp[i][j] = Math.min(Math.min(dp[i - 1][j - 1], dp[i - 1][j]), dp[i][j - 1]) + 1;
                }
            }
        }

        return dp[word1.length()][word2.length()];
    }

}
