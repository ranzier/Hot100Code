package LeetCodeHot100;

import java.util.Stack;

/*
给定一个经过编码的字符串，返回它解码后的字符串。

编码规则为: k[encoded_string]，表示其中方括号内部的 encoded_string 正好重复 k 次。注意 k 保证为正整数。

你可以认为输入字符串总是有效的；输入字符串中没有额外的空格，且输入的方括号总是符合格式要求的。

此外，你可以认为原始数据不包含数字，所有的数字只表示重复的次数 k ，例如不会出现像 3a 或 2[4] 的输入。

```java
输入：s = "3[a]2[bc]"
输出："aaabcbc"
 */
public class Solution071 {
    public static void main(String[] args) {
        String s="3[a]2[bc]";
        System.out.println(decodeString(s));
    }

    public static String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>(); //存放次数
        Stack<StringBuilder> resStack = new Stack<>(); //存放括号中的字符串
        StringBuilder currentStr = new StringBuilder();
        int k = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                // 计算完整的数字
                k = k * 10 + (c - '0');
            } else if (c == '[') {

                // 将当前的字符串和次数入栈
                countStack.push(k);
                resStack.push(currentStr);

                // 开始新的字符串
                currentStr = new StringBuilder();
                k = 0;
            } else if (c == ']') {

                // 结束当前字符串，取出对应的次数
                StringBuilder decodedStr = resStack.pop();

                int repeatTimes = countStack.pop();
                for (int i = 0; i < repeatTimes; i++) {
                    decodedStr.append(currentStr);
                }

                currentStr = decodedStr;  // 继续拼接上层字符串
            } else {
                currentStr.append(c);
            }
        }
        return currentStr.toString();
    }
}
