package LeetCodeHot100;

import java.util.HashMap;

/*
给定一个二叉树的根节点 root ，和一个整数 targetSum ，求该二叉树里节点值之和等于 targetSum 的 路径 的数目。

路径 不需要从根节点开始，也不需要在叶子节点结束，但是路径方向必须是向下的（只能从父节点到子节点）。

```java
输入：root = [10,5,-3,3,2,null,11,3,-2,null,1], targetSum = 8
输出：3
解释：和等于 8 的路径有 3 条，如图所示。
```
 */
public class Solution048 {
    public int pathSum(TreeNode root, long targetSum) {
        if (root == null)
            return 0;

        //依次将当前根结点作为一个树，左子树作为一个树，右子树作为一个树进行递归
        return dfs(root, targetSum) + pathSum(root.left, targetSum) + pathSum(root.right, targetSum);
    }

    public int dfs(TreeNode root, long target) {
        if (root == null)
            return 0;
        int count = 0;

        //如果当前结点等于Target则为一个路径
        if (root.val == target)
            count++;

        //递归左子树和右子树，将target减去当前结点的值
        count += dfs(root.left, target - root.val) + dfs(root.right, target - root.val);
        return count;
    }

    /*
    -------------------------------------------------------------------------------------------------------------
     */

    public int pathSum1(TreeNode root, int targetSum) {
        HashMap<Long, Integer> prefixSumCount = new HashMap<>();
        // 初始化前缀和为 0 的路径数量为 1（空路径）
        prefixSumCount.put(0L, 1);
        return dfs(root, 0, targetSum, prefixSumCount);
    }

    private int dfs(TreeNode node, long currSum, int targetSum, HashMap<Long, Integer> prefixSumCount) {
        if (node == null) return 0;

        // 更新当前前缀和
        currSum += node.val;

        // 检查是否存在从某个祖先节点到当前节点的路径和等于 targetSum
        int count = prefixSumCount.getOrDefault(currSum - targetSum, 0);

        // 记录当前前缀和出现次数
        prefixSumCount.put(currSum, prefixSumCount.getOrDefault(currSum, 0) + 1);

        // 递归进入左右子树
        count += dfs(node.left, currSum, targetSum, prefixSumCount);
        count += dfs(node.right, currSum, targetSum, prefixSumCount);

        // 回溯：撤销当前节点对前缀和的影响
        prefixSumCount.put(currSum, prefixSumCount.get(currSum) - 1);

        return count;
    }

}
