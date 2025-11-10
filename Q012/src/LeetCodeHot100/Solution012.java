package LeetCodeHot100;

/*
给你一个字符串 s 、一个字符串 t 。返回 s 中涵盖 t 所有字符的最小子串。如果 s 中不存在涵盖 t 所有字符的子串，则返回空字符串 "" 。

对于 t 中重复字符，我们寻找的子字符串中该字符数量必须不少于 t 中该字符数量。
如果 s 中存在这样的子串，我们保证它是唯一的答案。

输入：s = "ADOBECODEBANC", t = "ABC"
输出："BANC"
解释：最小覆盖子串 "BANC" 包含来自字符串 t 的 'A'、'B' 和 'C'。
 */

import java.util.HashMap;

public class Solution012 {
    public static void main(String[] args) {
        String s="ADOBECODEBANC";
        String t="ABC";

        String result = minWindow(s,t);

        System.out.println(result);
    }

    public static String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        // 记录 t 中的字符及其数量
        HashMap<Character, Integer> need = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        for (char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }

        int left = 0, right = 0;  // 滑动窗口左右指针
        int valid = 0;  // 记录窗口内满足条件的字符数
        int start = 0, minLen = Integer.MAX_VALUE;  // 记录最小子串的位置和长度

        while (right < s.length()) {
            char c = s.charAt(right); // 右侧字符进入窗口
            right++; // 右指针扩展窗口

            // 如果是 t 需要的字符，则更新窗口数据
            if (need.containsKey(c)) {
                window.put(c, window.getOrDefault(c, 0) + 1);
                if (window.get(c).equals(need.get(c))) {
                    valid++;  // 该字符的数量达标
                }
            }

            // 当窗口包含 t 的所有字符时，尝试收缩窗口
            while (valid == need.size()) {
                // 记录最小子串
                if (right - left < minLen) {
                    start = left;
                    minLen = right - left;
                }

                char d = s.charAt(left); // 左侧字符即将移出窗口
                left++; // 左指针收缩窗口

                if (need.containsKey(d)) {
                    if (window.get(d).equals(need.get(d))) {
                        valid--;  // 该字符不再满足要求
                    }
                    window.put(d, window.get(d) - 1);
                }
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
