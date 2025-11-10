package LeetCodeHot100;
/*
给你链表的头节点 head ，每 k 个节点一组进行翻转，请你返回修改后的链表。

k 是一个正整数，它的值小于或等于链表的长度。如果节点总数不是 k 的整数倍，那么请将最后剩余的节点保持原有顺序。

你不能只是单纯的改变节点内部的值，而是需要实际进行节点交换。

```java
输入：head = [1,2,3,4,5], k = 2
输出：[2,1,4,3,5]
```
 */
public class Solution031 {
    public static void main(String[] args) {

    }
    public static ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode headNode = new ListNode(0);
        headNode.next = head;
        ListNode prevGroupEnd = headNode;

        while (true) {
            ListNode start = prevGroupEnd.next;
            ListNode end = prevGroupEnd;

            // 找到 k 个节点
            for (int i = 0; i < k; i++) {
                end = end.next;
                if (end == null) return headNode.next;  // 不足 k 个，不翻转
            }

            ListNode nextGroupStart = end.next;
            end.next = null;  // 断开当前 k 个节点

            // 翻转 k 个节点
            ListNode newStart = reverse(start);

            // 连接翻转后的部分
            prevGroupEnd.next = newStart;
            start.next = nextGroupStart;  // 原 start 成为新尾巴

            // 更新 prevGroupEnd
            prevGroupEnd = start;
        }
    }

    // 反转链表
    public static ListNode reverse(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

}
