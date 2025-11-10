package LeetCodeHot100;

import java.util.Arrays;

/*
给你一个 非空 整数数组 nums ，除了某个元素只出现一次以外，其余每个元素均出现两次。找出那个只出现了一次的元素。

你必须设计并实现线性时间复杂度的算法来解决此问题，且该算法只使用常量额外空间。

```java
输入：nums = [2,2,1]
输出：1
```
 */
public class Solution096 {
    public static void main(String[] args) {
        int[] nums={2,2,3,3,1,1,6,6,5};
        System.out.println(singleNumber(nums));
    }

    public static int singleNumber(int[] nums) {
        Arrays.sort(nums);

        if(nums.length==1)
            return nums[0];

        for (int i = 1; i < nums.length; i+=2) {
            if(nums[i]!=nums[i-1])
                return nums[i-1];
        }

        return nums[nums.length-1];
    }

    public static int singleNumber2(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num;
        }
        return result;
    }

}
