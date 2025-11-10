package LeetCodeHot100;

/*
给你一个整数数组 nums 和一个整数 k ，请你统计并返回 该数组中和为 k 的子数组的个数 。
子数组是数组中元素的连续非空序列。

```java
输入：nums = [1,1,1], k = 2
输出：2

输入：nums = [1,2,3], k = 3
输出：2
```
 */

import java.util.HashMap;

public class Solution010 {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        int k=3;
        System.out.println(subarraySum(nums,k));
        System.out.println(subarraySum2(nums,k));
    }

    public static int subarraySum(int[] nums, int k) {
        int result = 0;
        if(nums==null||nums.length==0){
            return 0;
        }

        for(int i=0;i<nums.length-1;i++){
            int sum=nums[i];
            if(sum==k){
                result++;
            }

            for(int j=i+1;j<nums.length;j++){
                sum+=nums[j];
                if(sum==k){
                    result++;
                }
            }
        }

        if(nums[nums.length-1]==k)
            result++;

        return result;
    }

    public static int subarraySum2(int[] nums, int k) {
        int count = 0;
        int prefixSum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // 处理从索引0开始的子数组

        for (int num : nums) {
            prefixSum += num;  // 计算前缀和

            // 检查是否存在 prefixSum - k
            if (map.containsKey(prefixSum - k)) {
                count += map.get(prefixSum - k); // 统计满足条件的子数组个数
            }

            // 记录当前前缀和出现的次数
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }

        return count;
    }

}
