package LeetCodeHot100;

import java.util.ArrayList;
import java.util.List;

/*
给你一个单链表的头节点 head ，请你判断该链表是否为回文链表。如果是，返回 true ；否则，返回 false 。

```java
输入：head = [1,2,2,1]
输出：true
```
 */
public class Solution024 {
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        System.out.println(isPalindrome(head));
    }

    public static boolean isPalindrome(ListNode head) {
        ListNode p = head;
        //创建一个集合保存链表元素
        List<Integer> list =new ArrayList<>();

        while(p!=null){
            list.add(p.val);
            p=p.next;
        }

        p=head;

        //集合元素从后往前与链表元素从前往后进行比较
        for(int i=list.size()-1;i>=list.size()/2;i--){
            if(list.get(i)!=p.val) return false;
            p=p.next;
        }

        return true;
    }

    public static boolean isPalindrome2(ListNode head) {
        if (head == null || head.next == null) return true;

        // 1. 使用快慢指针找到链表的中点
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. 反转后半部分链表
        ListNode secondHalf = reverseList(slow);

        // 3. 进行回文判断
        ListNode p1 = head, p2 = secondHalf;
        while (p2 != null) {  // 只需要比较后半部分
            if (p1.val != p2.val) return false;
            p1 = p1.next;
            p2 = p2.next;
        }

        // 4. 可选：恢复链表
        reverseList(secondHalf);

        return true;
    }

    // 反转链表
    private static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }
}
