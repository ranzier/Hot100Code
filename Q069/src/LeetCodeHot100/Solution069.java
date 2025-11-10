package LeetCodeHot100;

import java.util.Stack;

/*
给定一个只包括 '('，')'，'{'，'}'，'['，']' 的字符串 s ，判断字符串是否有效。

有效字符串需满足：
1. 左括号必须用相同类型的右括号闭合。
2. 左括号必须以正确的顺序闭合。
3. 每个右括号都有一个对应的相同类型的左括号。

```java
输入：s = "()"
输出：true
```
 */
public class Solution069 {
    public static void main(String[] args) {

    }

    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<Character>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            //如果字符是左括号，则入栈
            if (c == '(' || c == '{' || c == '[')
                stack.push(c);

            //如果字符是右括号
            if (c == ')' || c == '}' || c == ']') {
                //为空返回false
                if (stack.isEmpty())
                    return false;

                //如果此时字符和栈顶元素相同，则弹出栈顶元素，否则返回false
                if (stack.peek() == '(' && c == ')' || stack.peek() == '{' && c == '}' || stack.peek() == '[' && c == ']') {
                    stack.pop();
                } else return false;
            }
        }

        return stack.isEmpty();
    }
}
