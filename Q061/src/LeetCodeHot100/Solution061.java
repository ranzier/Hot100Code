package LeetCodeHot100;


import java.util.ArrayList;
import java.util.List;

/*
给你一个字符串 s，请你将 s 分割成一些 子串，使每个子串都是 回文串 。返回 s 所有可能的分割方案。

```java
输入：s = "aab"
输出：[["a","a","b"],["aa","b"]]
 */
public class Solution061 {
    List<List<String>> res = new ArrayList<>();
    List<String> path = new ArrayList<>(); // 存储每个回文子串

    public List<List<String>> partition(String s) {
        partitionHelper(s, 0);
        return res;
    }

    public void partitionHelper(String s, int start) {
        if (start == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < s.length(); i++) {
            String sub = s.substring(start, i + 1); // 取出子串【start,i+1),左闭区间，右开区间

            if (isPalindrome(sub)) {
                path.add(sub); // 记录回文子串
                partitionHelper(s, i + 1); // 递归
                path.removeLast(); // 回溯，移除最后加入的子串
            }
        }
    }

    // 回文判断
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }


}



