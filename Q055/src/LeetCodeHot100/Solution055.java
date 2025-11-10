package LeetCodeHot100;

import java.util.ArrayList;
import java.util.List;

/*
给定一个不含重复数字的数组 nums ，返回其 所有可能的全排列 。你可以 按任意顺序 返回答案。

```java
输入：nums = [1,2,3]
输出：[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
```
 */
public class Solution055 {
    List<List<Integer>> result = new ArrayList<>();// 存储最终的全排列结果
    List<Integer> path = new ArrayList<>();// 存储当前排列的路径
    boolean[] visited;// 记录某个元素是否被使用

    public List<List<Integer>> permute(int[] nums) {
        if (nums == null || nums.length == 0)
            return result;

        // 初始化 visited 数组，长度等于输入数组长度，初始值默认为 false
        visited = new boolean[nums.length];

        permuteHelper(nums);
        return result;
    }

    // 递归回溯函数
    public void permuteHelper(int[] nums) {
        // 终止条件：当前排列的长度等于输入数组长度
        if (path.size() == nums.length) {
            // 返回当前路径
            result.add(new ArrayList<>(path));
            return;
        }

        // 遍历所有元素，尝试加入排列
        for (int i = 0; i < nums.length; i++) {
            // 如果当前元素已被使用，则跳过
            if (visited[i])
                continue;

            // 选择当前元素
            path.add(nums[i]);
            visited[i] = true;

            // 递归进入下一层
            permuteHelper(nums);

            // 撤销选择，进行回溯
            path.removeLast();
            visited[i] = false;
        }
    }
}
