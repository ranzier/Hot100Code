package LeetCodeHot100;
/*
给你一个整数数组 nums，返回 数组 answer ，其中 answer[i] 等于 nums 中除 nums[i] 之外其余各元素的乘积 。
题目数据 保证 数组 nums之中任意元素的全部前缀元素和后缀的乘积都在  32 位 整数范围内。
请不要使用除法，且在 O(n) 时间复杂度内完成此题。

```java
输入: nums = [1,2,3,4]
输出: [24,12,8,6]
```
 */
public class Solution016 {
    public static void main(String[] args) {
        int[] nums={1,2,3,4};
        int[] nums2=productExceptSelf2(nums);
        for(int i=0;i<nums2.length;i++)
            System.out.print(nums2[i]+" ");
    }

    public static int[] productExceptSelf(int[] nums) {
        int[] result=new int[nums.length];
        for(int i=0;i<nums.length;i++)
            result[i]=multiply(nums,i);
        return result;
    }

    public static int multiply(int[] nums, int k) {
        int result=1;
        for(int i=0;i<k;i++)
            result*=nums[i];
        for(int i=k+1;i<nums.length;i++)
            result*=nums[i];
        return result;
    }

    public static int[] productExceptSelf2(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        // 计算前缀积（prefix product），并存入 result 数组
        result[0] = 1; // 第一个元素前面没有数，默认为 1
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // 计算后缀积（suffix product），同时直接更新 result 数组
        int suffix = 1; // 初始后缀积为 1
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;  // 乘以当前的后缀积
            suffix *= nums[i];     // 更新后缀积
        }

        return result;
    }



}
