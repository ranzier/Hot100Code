package LeetCodeHot100;

import java.util.Arrays;

/*
给你一个未排序的整数数组 nums ，请你找出其中没有出现的最小的正整数。
请你实现时间复杂度为 O(n) 并且只使用常数级别额外空间的解决方案。

```java
示例 1：
输入：nums = [1,2,0]
输出：3
解释：范围 [1,2] 中的数字都在数组中。

示例 2：
输入：nums = [3,4,-1,1]
输出：2
解释：1 在数组中，但 2 没有。
 */
public class Solution017 {
    public static void main(String[] args) {
//        int[] nums = {1,6,3,12,5,6,7,8,9};
        int[] nums = {1,2,0};
        System.out.println(firstMissingPositive(nums));
    }

    public static int firstMissingPositive(int[] nums) {
        //先对数组排序
        Arrays.sort(nums);

        int minNum=0;
        int k=-1;

        //找到第一个大于0的元素的索引
        for (int i = 0;i<nums.length; i++) {
            if(nums[i]>0){
                k=i;//第i个元素开始大于0
                minNum=nums[i];
                break;
            }
        }

        //如果这个元素大于1或者小于0，返回1
        if(k==-1||minNum>1)
            return 1;

        for(int i=k;i<nums.length-1;i++){
            //遍历后面的元素，如果该元素的下一个元素不是该元素+1并且该元素不等于下一个元素，则返回元素+1
            if((nums[i]+1)!=nums[i+1]&&nums[i]!=nums[i+1])
                return nums[i]+1;
        }
        //返回最后一个元素+1
        return nums[nums.length-1]+1;
    }

    public static int firstMissingPositive2(int[] nums) {
        int n = nums.length;

        // 1. 将每个数放到正确的位置上，即 nums[i] = i + 1
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                swap(nums, i, nums[i] - 1);
            }
        }

        // 2. 找到第一个 nums[i] != i + 1 的位置，返回 i + 1
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }

        // 3. 若数组是 [1,2,3,4] 这样完整的，则返回 n+1
        return n + 1;
    }

    // 交换 nums[a] 和 nums[b]
    private static void swap(int[] nums, int a, int b) {
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

}
