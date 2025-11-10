package LeetCodeHot100;
/*
给你链表的头结点 head ，请将其按 升序 排列并返回 排序后的链表 。

```java
输入：head = [4,2,1,3]
输出：[1,2,3,4]
```
 */
public class Solution033 {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null)
            return head;

        //将链表从中间分割成两个链表
        ListNode mid = getMiddle(head);
        ListNode rightHead = mid.next;
        mid.next = null; //断开前一个链表

        //递归排序分割后的两块链表
        ListNode left = sortList(head);
        ListNode right = sortList(rightHead);

        //将链表归并
        return merge(left, right);
    }


    //找到链表中间结点
    public ListNode getMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    //归并两个链表
    public ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;

        //依次比较两个链表的结点的大小，小的加上去
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                cur.next = l1;
                l1 = l1.next;
            } else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }

        //看哪个链表有剩余的，加上去
        if (l1 != null) cur.next = l1;
        if (l2 != null) cur.next = l2;

        return dummy.next;
    }
}
