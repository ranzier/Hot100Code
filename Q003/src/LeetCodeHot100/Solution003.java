package LeetCodeHot100;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。
请你设计并实现时间复杂度为 O(n) 的算法解决此问题。

输入：nums = [100,4,200,1,3,2]
输出：4
解释：最长数字连续序列是 [1, 2, 3, 4]。它的长度为 4。

*/
public class Solution003 {
    public static void main(String[] args) {
//        int[] nums = {1, 2, 3, 4, 5, 6,111, 7, 8, 9, 10};
        int[] nums1={1,0,1,0,3,2,2};

//        System.out.println(longestConsecutive(nums));
        System.out.println(longestConsecutive2(nums1));
    }

    public static int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        int res = 0;
        int max=0;
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int[] nums1=  set.stream().mapToInt(i -> i).toArray();

        Arrays.sort(nums1);

        for(int i=1;i<nums1.length;i++){

            if(nums1[i]==nums1[i-1]+1){
                max++;
                if(max>res)
                    res = max;
            }else{
                max=0;
            }
        }

        return res+1;
    }

    public static int longestConsecutive2(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num); // 添加到 HashSet 去重
        }

        int maxLen = 0;

        for (int num : set) {
            // 只有当 num-1 不在集合中时，才从 num 开始找
            if (!set.contains(num - 1)) {
                int currNum = num;
                int currLen = 1;

                // 不断查找 num+1，num+2...
                while (set.contains(currNum + 1)) {
                    currNum++;
                    currLen++;
                }

                maxLen = Math.max(maxLen, currLen);
            }
        }

        return maxLen;
    }

}
