package LeetCodeHot100;

import java.util.Arrays;

/*
给定一个包含 n + 1 个整数的数组 nums ，其数字都在 [1, n] 范围内（包括 1 和 n），可知至少存在一个重复的整数。

假设 nums 只有 一个重复的整数 ，返回 这个重复的数 。

你设计的解决方案必须 不修改 数组 nums 且只用常量级 O(1) 的额外空间。

```java
输入：nums = [1,3,4,2,2]
输出：2
```
 */
public class Solution100 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 9};
        System.out.println(findDuplicate(nums));

    }

    public static int findDuplicate(int[] nums) {
        int fast = 0, slow = 0;

        // 使用快慢指针寻找相遇点
        while (true) {
            fast = nums[nums[fast]]; // 快指针每次移动两步
            slow = nums[slow]; // 慢指针每次移动一步

            // 当快慢指针相遇时，说明存在环
            if (slow == fast) {
                fast = 0; // 重新将快指针置于起点

                // 通过第二次相遇点确定重复的数字
                while (nums[slow] != nums[fast]) {
                    fast = nums[fast]; // 快指针每次移动一步
                    slow = nums[slow]; // 慢指针每次移动一步
                }

                return nums[slow]; // 返回找到的重复数字
            }
        }
    }

}
