package LeetCodeHot100;

import java.util.ArrayList;
import java.util.List;

/*
给定一个仅包含数字 2-9 的字符串，返回所有它能表示的字母组合。答案可以按 任意顺序 返回。

给出数字到字母的映射如下（与电话按键相同）。注意 1 不对应任何字母。

```java
输入：digits = "23"
输出：["ad","ae","af","bd","be","bf","cd","ce","cf"]
 */
public class Solution057 {
    List<String> result = new ArrayList<>();    // 用于存储最终的组合结果
    List<Character> path = new ArrayList<>();    // 用于存储当前递归路径上的字符

    // 用于映射数字到对应的字母字符
    String[] mapString = {
            " ", " ", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        // 如果输入为空，则直接返回空列表
        if (digits == null || digits.length() == 0)
            return result;

        // 进行回溯搜索
        letterCombinationsHelper(digits, 0);
        return result;
    }

    public void letterCombinationsHelper(String digits, int index) {
        // 递归终止条件：当索引等于字符串长度时，表示已经生成了一个完整的组合
        if (index == digits.length()) {

            // 将 path 中的字符拼接成字符串并加入结果列表
            StringBuilder sb = new StringBuilder();
            for (char c : path) {
                sb.append(c);
            }
            result.add(sb.toString());
            return;
        }

        // 取出当前索引对应的数字，并找到其对应的字母字符串
        String str = mapString[digits.charAt(index) - '0'];

        // 遍历该数字对应的所有字母
        for (int i = 0; i < str.length(); i++) {
            // 选择当前字母，加入路径
            path.add(str.charAt(i));
            // 递归处理下一个数字
            letterCombinationsHelper(digits, index + 1);
            // 撤销选择（回溯）
            path.removeLast();
        }
    }
}
