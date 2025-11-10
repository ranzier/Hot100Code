package LeetCodeHot100;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/*
给你一个字符串 s 和一个字符串列表 wordDict 作为字典。如果可以利用字典中出现的一个或多个单词拼接出 s 则返回 true。

注意：不要求字典中出现的单词全部都使用，并且字典中的单词可以重复使用。

```java
输入: s = "leetcode", wordDict = ["leet", "code"]
输出: true
解释: 返回 true 因为 "leetcode" 可以由 "leet" 和 "code" 拼接成。
```
 */
public class Solution086 {
    public static void main(String[] args) {
        String s = "leetcode";
        List<String> wordDict = new ArrayList<>();
        wordDict.add("leet");
        wordDict.add("code");
        System.out.println(wordBreak(s, wordDict));
    }

    public static boolean wordBreak(String s, List<String> wordDict) {
        // 将单词字典转换为 HashSet 以加速查找
        HashSet<String> set = new HashSet<>(wordDict);

        // valid[i] 表示 s 的前 i 个字符是否可以由字典中的单词拼接而成
        boolean[] valid = new boolean[s.length() + 1];

        // 空字符串可以被拆分，因此 valid[0] 设为 true
        valid[0] = true;

        // 遍历字符串 s 的所有前缀
        for (int i = 1; i <= s.length(); i++) {
            // 遍历所有可能的分割点 j（j < i）
            for (int j = 0; j < i && !valid[i]; j++) {
                // 如果 s[j:i] 存在于字典中，且 s 的前 j 个字符可以拆分（valid[j] 为 true），则 valid[i] 设为 true
                if (set.contains(s.substring(j, i)) && valid[j]) {
                    valid[i] = true;
                }
            }
        }

        // 返回整个字符串 s 是否可以被拼接
        return valid[s.length()];
    }

}
