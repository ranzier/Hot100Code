package LeetCodeHot100;

import java.util.ArrayList;
import java.util.List;

/*
给你一个二叉树的根节点 root ，判断其是否是一个有效的二叉搜索树。

有效 二叉搜索树定义如下：
* 节点的左子树只包含 小于 当前节点的数。
* 节点的右子树只包含 大于 当前节点的数。
* 所有左子树和右子树自身必须也是二叉搜索树。

```java
输入：root = [2,1,3]
输出：true
```
 */
public class Solution043 {
    //创建一个集合保存二叉树元素
    List<Integer> list = new ArrayList<>();

    public boolean isValidBST(TreeNode root) {
        inorderTraversal(root);
        //中序遍历如果是一个升序的结果，则返回true
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i) >= list.get(i + 1))
                return false;
        }

        return true;
    }

    //中序遍历
    public void inorderTraversal(TreeNode root) {
        if (root == null) return;
        inorderTraversal(root.left);
        list.add(root.val);
        inorderTraversal(root.right);
    }


    public boolean isValidBST1(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isValidBST(TreeNode node, long min, long max) {
        if (node == null) return true;

        // 检查当前节点是否在允许范围内
        if (node.val <= min || node.val >= max) return false;

        // 递归检查左右子树
        return isValidBST(node.left, min, node.val) && isValidBST(node.right, node.val, max);
    }

}
