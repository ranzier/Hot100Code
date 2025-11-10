package LeetCodeHot100;
/*
给你一个字符串 s，找到 s 中最长的 回文 子串。

```java
输入：s = "babad"
输出："bab"
解释："aba" 同样是符合题意的答案。
```
 */
public class Solution093 {
    public static void main(String[] args) {
        String s = "babad";
        System.out.println(longestPalindrome(s));
    }

    public static String longestPalindrome(String s) {
        int maxLen = 0;
        int left = 0, right = 0;
        //dp[i][j]:从i到j的子串是不是回文的
        boolean[][] dp = new boolean[s.length()][s.length()];

        //i必须要从后往前遍历
        for (int i = s.length() - 1; i >= 0; i--) {
            //j从i开始往后遍历
            for (int j = i; j < s.length(); j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    if (j == i || j == i + 1) {
                        dp[i][j] = true;
                    } else {
                        if (dp[i + 1][j - 1]) {
                            dp[i][j] = true;
                        }
                    }
                }

                if (dp[i][j]) {
                    if (j - i > maxLen) {
                        maxLen = j - i;
                        left = i;
                        right = j;
                    }
                }
            }
        }

        return s.substring(left, right + 1);
    }
}
