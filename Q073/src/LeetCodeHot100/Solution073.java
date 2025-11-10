package LeetCodeHot100;

import java.util.ArrayDeque;
import java.util.Deque;

/*
给定 n 个非负整数，用来表示柱状图中各个柱子的高度。每个柱子彼此相邻，且宽度为 1 。

求在该柱状图中，能够勾勒出来的矩形的最大面积。

```java
输入：heights = [2,1,5,6,2,3]
输出：10
解释：最大的矩形为图中红色区域，面积为 10
```
 */
public class Solution073 {
    public static void main(String[] args) {
        int[] heights={2,1,5,6,2,3};
        System.out.println(largestRectangleArea(heights));
    }

    public static int largestRectangleArea(int[] heights) {
        // 使用单调栈（存储柱子的索引）来计算最大矩形面积
        Deque<Integer> stack = new ArrayDeque<>();
        int area = 0;

        // 遍历数组，并在最后额外处理一次栈中剩余的元素
        for (int i = 0; i <= heights.length; i++) {
            int h;
            // 当遍历到最后一个位置时，假设一个高度为 0 的柱子，以便清空栈
            if (i == heights.length) {
                h = 0;
            } else {
                h = heights[i];
            }

            // 维护单调递增栈（栈中存放的是索引）
            // 如果当前柱子的高度 h 小于栈顶索引对应的柱子高度，则说明栈顶柱子的右边界确定
            while (!stack.isEmpty() && h < heights[stack.peek()]) {
                int height = heights[stack.pop()]; // 弹出栈顶元素，表示以该柱子为高的矩形结束
                int width;

                // 如果栈为空，说明当前弹出的柱子是所有柱子中最矮的，其宽度是 `i`
                if (stack.isEmpty()) {
                    width = i;
                } else {
                    //宽度 = 右边界 i - 左边界 stack.peek() - 1
                    // 否则，矩形的宽度是 `i - stack.peek() - 1`
                    // 其中 `stack.peek()` 是左边第一个比它小的柱子
                    width = i - stack.peek() - 1;
                }

                area = Math.max(area, width * height);
            }

            // 将当前柱子索引入栈，确保栈内索引对应的高度是递增的
            stack.push(i);
        }
        return area;
    }
}
