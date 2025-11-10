package LeetCodeHot100;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
给你一个字符串 s 。我们要把这个字符串划分为尽可能多的片段，同一字母最多出现在一个片段中。例如，字符串 "ababcc" 能够被分为 ["abab", "cc"]，但类似 ["aba", "bcc"] 或 ["ab", "ab", "cc"] 的划分是非法的。

注意，划分结果需要满足：将所有划分结果按顺序连接，得到的字符串仍然是 s 。

返回一个表示每个字符串片段的长度的列表。

```java
输入：s = "ababcbacadefegdehijhklij"
输出：[9,7,8]
解释：
划分结果为 "ababcbaca"、"defegde"、"hijhklij" 。
每个字母最多出现在一个片段中。
像 "ababcbacadefegde", "hijhklij" 这样的划分是错误的，因为划分的片段数较少
 */
public class Solution080 {
    public static void main(String[] args) {
        String s = "qiejxqfnqceocmy";
        List<Integer> list = partitionLabels(s);
        for (Integer i : list)
            System.out.print(i + ", ");
    }

    public static List<Integer> partitionLabels(String s) {
        List<Integer> list = new ArrayList<>();
        HashMap<Character, Integer> map = new HashMap<>();

        // 使用哈希表：记录每个字符在字符串中最后出现的位置
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            map.put(c, i);
        }

        // 划分字符串
        for (int i = 0; i < s.length(); i++) {
            // 如果字符只出现一次，则它单独构成一个划分
            if (map.get(s.charAt(i)) == i) {
                list.add(1);
                continue;
            }

            // 记录当前划分的结束位置
            int nextIndex = map.get(s.charAt(i));
            // 在当前划分的范围内继续寻找，确保包含所有字符的最后出现位置
            for (int j = i + 1; j < nextIndex; j++) {
                if (map.get(s.charAt(j)) > nextIndex)
                    nextIndex = map.get(s.charAt(j)); // 更新划分的结束位置
            }
            list.add(nextIndex - i + 1); // 计算当前划分的长度
            i = nextIndex; // 移动 i 到当前划分的结束位置
        }
        return list;
    }

}
