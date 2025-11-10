package LeetCodeHot100;
/*
给你两个单链表的头节点 headA 和 headB ，请你找出并返回两个单链表相交的起始节点。如果两个链表不存在相交节点，返回 null 。
 */
public class Solution022 {
    public static void main(String[] args) {
        ListNode headA = new ListNode(1);
        ListNode headB = new ListNode(2);
        System.out.println(getIntersectionNode(headA, headB));
    }

    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode tempA = headA;
        while (tempA != null) {
            ListNode tempB = headB; // **每次遍历 headA 的一个节点，都要重新遍历 headB**
            while (tempB != null) {
                if (tempA == tempB) return tempA; // **找到相交点**
                tempB = tempB.next;
            }
            tempA = tempA.next;
        }

        return null; // **如果没有相交节点**
    }

    public ListNode getIntersectionNode2(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) return null;

        ListNode pA = headA, pB = headB;

        while (pA != pB) {
            if (pA == null)
                pA = headB;
            else
                pA = pA.next;

            if (pB == null)
                pB = headA;
            else
                pB = pB.next;
        }
        return pA;
    }
}

