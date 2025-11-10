package LeetCodeHot100;


import java.util.ArrayList;
import java.util.List;

/*
给定一个二叉树的根节点 root ，返回 它的 中序 遍历 。

```java
输入：root = [1,null,2,3]
输出：[1,3,2]
 */
public class Solution036 {
    public static void main(String[] args) {

    }
    //左根右
    public List<Integer> inorderTraversal(TreeNode root) {
        if (root == null)
            return new ArrayList<>();
        List<Integer> result = new ArrayList<>();

        //递归
        fun(root, result);

        return result;
    }

    public void fun(TreeNode root,List<Integer> result) {
        if(root == null)
            return;

        //左根右
        fun(root.left,result);
        result.add(root.val);
        fun(root.right,result);
    }
}
