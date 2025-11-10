package LeetCodeHot100;

/*
给你一个整数数组 nums ，
判断是否存在三元组 [nums[i], nums[j], nums[k]] 满足 i != j、i != k 且 j != k ，
同时还满足 nums[i] + nums[j] + nums[k] == 0 。
请你返回所有和为 0 且不重复的三元组。

注意：答案中不可以包含重复的三元组。


输入：nums = [-1,0,1,2,-1,-4]
输出：[[-1,-1,2],[-1,0,1]]
解释：
nums[0] + nums[1] + nums[2] = (-1) + 0 + 1 = 0 。
nums[1] + nums[2] + nums[4] = 0 + 1 + (-1) = 0 。
nums[0] + nums[3] + nums[4] = (-1) + 2 + (-1) = 0 。
不同的三元组是 [-1,0,1] 和 [-1,-1,2] 。
注意，输出的顺序和三元组的顺序并不重要。
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Solution006 {
    public static void main(String[] args) {
        int[] nums = {-1,0,1,2,-1,-4};
//        System.out.print(threeSum(nums));
        System.out.print(threeSum2(nums));

    }

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
            for(int j=i+1;j<nums.length-1;j++){
                for(int k=j+1;k<nums.length;k++){
                    if(nums[i]+nums[j]+nums[k]==0){
                        int[] temp = {nums[i],nums[j],nums[k]};
                        Arrays.sort(temp);
                        if(!isSameNums(temp,result)){
                            List<Integer> list = new ArrayList<>();
                            list.add(temp[0]);
                            list.add(temp[1]);
                            list.add(temp[2]);
                            result.add(list);
                        }
                    }
                }
            }
        }

        return result;
    }

    public static boolean isSameNums(int[] temp,List<List<Integer>> result){
        Integer[] newTemp = new Integer[temp.length];
        for(int i=0;i<temp.length;i++){
            newTemp[i] = temp[i];
        }

        for(List r:result){
            if(newTemp[0]==r.get(0)&&newTemp[1]==r.get(1)&&newTemp[2]==r.get(2)){
                return true;
            }
        }
        return false;
    }


    public static List<List<Integer>> threeSum2(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums); // 先排序

        for (int i = 0; i < nums.length - 2; i++) {
            // 跳过重复的 `nums[i]`
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1, right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // 跳过重复的 `left` 和 `right`
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < 0) {
                    left++; // 和太小，移动左指针
                } else {
                    right--; // 和太大，移动右指针
                }
            }
        }

        return result;
    }
}
