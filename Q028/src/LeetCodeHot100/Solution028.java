package LeetCodeHot100;
/*
给你两个 非空 的链表，表示两个非负的整数。它们每位数字都是按照 逆序 的方式存储的，并且每个节点只能存储 一位 数字。

请你将两个数相加，并以相同形式返回一个表示和的链表。

你可以假设除了数字 0 之外，这两个数都不会以 0 开头。

```java
输入：l1 = [2,4,3], l2 = [5,6,4]
输出：[7,0,8]
解释：342 + 465 = 807.
```
 */
public class Solution028 {
    public static void main(String[] args) {

    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // 创建一个新的链表用来保存最终结果
        ListNode l3 = new ListNode(0);
        ListNode head = l3; // 记录结果链表的头部
        int carry = 0;

        // 遍历两个链表，直到两个链表都遍历完
        while (l1 != null || l2 != null) {
            int x = 0, y = 0;

            if (l1 != null) {
                x = l1.val;
            }
            if (l2 != null) {
                y = l2.val;
            }

            // 计算当前位的和与进位
            int sum = x + y + carry;
            carry = sum / 10;

            // 取当前位的数字，创建新节点
            ListNode newNode = new ListNode(sum % 10);
            l3.next = newNode;
            l3 = l3.next;

            // 继续遍历 l1 和 l2
            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }
        }

        // 如果最后还有进位，创建一个新的节点
        if (carry > 0) {
            ListNode newNode = new ListNode(carry);
            l3.next = newNode;
        }

        return head.next; // 返回头节点
    }

}
