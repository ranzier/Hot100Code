package LeetCodeHot100;

import java.util.ArrayList;
import java.util.List;

/*
给你一个整数数组 nums ，数组中的元素 互不相同 。返回该数组所有可能的子集（幂集）。

解集 不能 包含重复的子集。你可以按 任意顺序 返回解集。

```java
输入：nums = [1,2,3]
输出：[[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
 */
public class Solution056 {
    List<List<Integer>> result = new ArrayList<List<Integer>>();//保存最终结果
    List<Integer> path=new ArrayList<>();//保存当前路径下的结果

    public List<List<Integer>> subsets(int[] nums) {
        subsetsHelper(nums, 0);
        return result;
    }

    public void subsetsHelper(int[] nums,int start){
        //返回当前每一种情况的子集
        result.add(new ArrayList<>(path));

        //遍历完整个数组之后结束
        if(start>nums.length){
            return;
        }

        for(int i=start;i<nums.length;i++){
            path.add(nums[i]);
            subsetsHelper(nums,i+1);
            path.removeLast();//撤销，回溯
        }
    }

}
