package LeetCodeHot100;
/*
给你一个只包含 '(' 和 ')' 的字符串，找出最长有效（格式正确且连续）括号子串的长度。

```java
输入：s = "(()"
输出：2
解释：最长有效括号子串是 "()"
```
 */
public class Solution090 {
    public static void main(String[] args) {
        String s = "(()";
        System.out.println(longestValidParentheses(s));
    }

    public static int longestValidParentheses(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        int n = s.length();
        // dp[i] 表示以 s[i] 结尾的最长有效括号子串长度
        int[] dp = new int[n];
        int maxLen = 0; // 记录最长有效括号子串的长度

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == '(') {
                dp[i] = 0;
            }

            // 只有当前字符是 ')' 时才有可能形成有效括号
            if (s.charAt(i) == ')') {

                // 情况1：前一个字符是 '('，可以直接与它配对形成 "()"
                if (s.charAt(i - 1) == '(') {
                    if (i >= 2) { // 如果 i >= 2，则需要加上 dp[i - 2]，表示连接前面的有效括号子串
                        dp[i] = dp[i - 2] + 2;
                    } else { // 如果 i < 2，说明 "()" 是当前能形成的唯一有效子串
                        dp[i] = 2;
                    }
                }

                // 情况2：前一个字符是 ')'，需要看 i-dp[i-1]-1 是否是 '('，才能形成有效括号
                else {
                    // 只有 i - dp[i - 1] - 1 在有效范围内且 s[i - dp[i - 1] - 1] == '('，才能形成匹配
                    if (i - dp[i - 1] - 1 >= 0 && s.charAt(i - dp[i - 1] - 1) == '(') {
                        dp[i] = dp[i - 1] + 2;

                        // 如果 i - dp[i - 1] - 1 前面还有有效括号子串，则需要加上它的长度
                        if (i - dp[i - 1] - 1 - 1 >= 0) {
                            dp[i] += dp[i - dp[i - 1] - 1 - 1];
                        }
                    }
                }

                // 记录最大值
                maxLen = Math.max(maxLen, dp[i]);
            }
        }

        return maxLen;
    }
}
