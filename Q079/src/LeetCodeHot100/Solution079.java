package LeetCodeHot100;
/*
给定一个长度为 n 的 0 索引整数数组 nums。初始位置为 nums[0]。

每个元素 nums[i] 表示从索引 i 向后跳转的最大长度。换句话说，如果你在 nums[i] 处，你可以跳转到任意 nums[i + j] 处:
* 0 <= j <= nums[i]
* i + j < n

返回到达 nums[n - 1] 的最小跳跃次数。生成的测试用例可以到达 nums[n - 1]。

```java
输入: nums = [2,3,1,1,4]
输出: 2
解释: 跳到最后一个位置的最小跳跃数是 2。
     从下标为 0 跳到下标为 1 的位置，跳 1 步，然后跳 3 步到达数组的最后一个位置。
```
 */
public class Solution079 {
    public static void main(String[] args) {
        int[] nums = {2, 3, 1, 1, 4};
        System.out.println(jump(nums));
    }

    public static int jump(int[] nums) {
        int count = 0;
        for (int i = 0; i < nums.length - 1; ) {
            //如果当前位置已经能到达终点，count++,跳出循环
            if (nums[i] + i >= nums.length - 1) {
                count++;
                break;
            }

            //局部最优，找到下一个能跳的最远的位置，找最大的(下一个位置索引加上下一个位置最大跳跃距离)
            int nextNum = 0, nextJump = i;
            for (int j = i + 1; j <= i + nums[i]; j++) {
                if (j + nums[j] >= nextNum) {
                    nextJump = j;
                    nextNum = j + nums[j];
                }
            }
            i = nextJump;
            count++;
        }
        return count;
    }
}
