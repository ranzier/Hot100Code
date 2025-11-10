package LeetCodeHot100;
/*
给定一个二叉树, 找到该树中两个指定节点的最近公共祖先。

百度百科中最近公共祖先的定义为：“对于有根树 T 的两个节点 p、q，最近公共祖先表示为一个节点 x，满足 x 是 p、q 的祖先且 x 的深度尽可能大（一个节点也可以是它自己的祖先）。”

```java
输入：root = [3,5,1,6,2,0,8,null,null,7,4], p = 5, q = 1
输出：3
解释：节点 5 和节点 1 的最近公共祖先是节点 3 。
```
 */
public class Solution049 {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //先看根结点是不是祖先(理论上，一定是祖先，但不一定是最近的祖先)
        if(root==null||root==p||root==q)
            return root;

        //找找最近的祖先，先看左子树，再看右子树
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        //如果在左右子树上找到了最近祖先，一定只有其中一个子树是最近的
        if(left==null)
            return right;
        if(right==null)
            return left;

        //如果左右子树没找到，还是返回根结点
        return root;
    }
}
