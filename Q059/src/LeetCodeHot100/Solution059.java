package LeetCodeHot100;

import java.util.ArrayList;
import java.util.List;

/*
数字 n 代表生成括号的对数，请你设计一个函数，用于能够生成所有可能的并且 有效的 括号组合。

```java
输入：n = 3
输出：["((()))","(()())","(())()","()(())","()()()"]
```
 */
public class Solution059 {

    List<String> res = new ArrayList<>();
    List<Character> path = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        generateParenthesisHelper(n, n);
        return res;
    }

    public void generateParenthesisHelper(int left, int right) {
        // 递归终止条件：如果左右括号都用完了，加入结果
        if (left == 0 && right == 0) {
            StringBuilder sb = new StringBuilder();
            for (char c : path) {
                sb.append(c);
            }
            res.add(sb.toString());
            return;
        }

        // 只有剩余的左括号数量大于 0 时，才可以选择左括号
        if (left > 0) {
            path.add('(');
            generateParenthesisHelper(left - 1, right);
            path.removeLast();
        }

        // 只有右括号剩余数量大于左括号时，才可以选择右括号
        if (right > left) {
            path.add(')');
            generateParenthesisHelper(left, right - 1);
            path.removeLast();
        }
    }
}
