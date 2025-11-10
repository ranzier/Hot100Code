package LeetCodeHot100;

/*
给你一个整数数组 nums，有一个大小为 k 的滑动窗口从数组的最左侧移动到数组的最右侧。
你只可以看到在滑动窗口内的 k 个数字。滑动窗口每次只向右移动一位。
返回 滑动窗口中的最大值。

```java
示例 1：
输入：nums = [1,3,-1,-3,5,3,6,7], k = 3
输出：[3,3,5,5,6,7]
解释：
滑动窗口的位置                最大值
---------------               -----
[1  3  -1] -3  5  3  6  7       3
 1 [3  -1  -3] 5  3  6  7       3
 1  3 [-1  -3  5] 3  6  7       5
 1  3  -1 [-3  5  3] 6  7       5
 1  3  -1  -3 [5  3  6] 7       6
 1  3  -1  -3  5 [3  6  7]      7

示例 2：
输入：nums = [1], k = 1
输出：[1]
```
 */

import java.util.Deque;
import java.util.LinkedList;

public class Solution011 {
    public static void main(String[] args) {
        int[] nums={1,3,-1,-3,5,3,6,7};
        int k=3;

        int[] res= maxSlidingWindow2(nums,k);
        for(int i:res)
            System.out.print(i+", ");
    }

    public static int[] maxSlidingWindow(int[] nums, int k) {
        int[] result=new int[nums.length-k+1];

        for(int i=0;i<nums.length-k+1;i++){
            int maxNum=nums[i];
            for(int j=1;j<k;j++){
                if(maxNum<nums[i+j]){
                    maxNum=nums[i+j];
                }
            }
            result[i]=maxNum;
        }
        return result;
    }


    public static int[] maxSlidingWindow2(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            // 移除超出窗口范围的元素
            if (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }

            // 维持队列单调递减，移除队尾小于当前元素的索引
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }

            // 添加当前元素索引
            deque.offerLast(i);

            // 记录窗口最大值
            if (i >= k - 1) {
                result[i - k + 1] = nums[deque.peekFirst()];
            }
        }

        return result;
    }

}
