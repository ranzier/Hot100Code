package LeetCodeHot100;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

/*
给定一个整数数组 temperatures ，表示每天的温度，返回一个数组 answer ，其中 answer[i] 是指对于第 i 天，下一个更高温度出现在几天后。如果气温在这之后都不会升高，请在该位置用 0 来代替。

```java
输入: temperatures = [73,74,75,71,69,72,76,73]
输出: [1,1,4,2,1,1,0,0]
```
 */
public class Solution072 {
    public static void main(String[] args) {
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        int[] res = dailyTemperatures(temperatures);
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
    }

    public static int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length]; //res数组存储最终结果
        Deque<Integer> stack = new ArrayDeque<>(); //定义一个单调栈

        for (int i = 0; i < temperatures.length; i++) {
            //只有栈为空或者当前温度比栈顶温度小的时候，入栈
            if (stack.isEmpty() || temperatures[i] <= temperatures[stack.peek()]) {
                stack.push(i);
            }

            //如果当前温度比栈顶温度大
            if (temperatures[i] > temperatures[stack.peek()]) {
                while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[i]) {
                    res[stack.peek()] = i - stack.peek();
                    stack.pop();
                }
                stack.push(i);
            }
        }

        return res;
    }
}
