package LeetCodeHot100;
/*
给你一个链表，两两交换其中相邻的节点，并返回交换后链表的头节点。你必须在不修改节点内部的值的情况下完成本题（即，只能进行节点交换）。

```java
输入：head = [1,2,3,4]
输出：[2,1,4,3]
```
 */
public class Solution030 {
    public static void main(String[] args) {

    }

    public ListNode swapPairs(ListNode head) {
        if (head == null || head.next == null) return head;

        //创建一个新的头节点
        ListNode newHead = new ListNode(0); 
        newHead.next = head;

        //curNode用来创建新链表的当前结点
        ListNode curNode = newHead;

        while (head != null && head.next != null) {
            ListNode first = head;         // 第一个节点
            ListNode second = head.next;   // 第二个节点

            // 交换
            first.next = second.next;
            second.next = first;
            curNode.next = second; // 更新前一个节点指向新的头

            // 更新指针，准备下一次交换
            curNode = first;
            head = first.next;
        }

        return newHead.next;
    }

}
