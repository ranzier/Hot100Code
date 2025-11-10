package LeetCodeHot100;

import java.util.PriorityQueue;

/*
给定整数数组 nums 和整数 k，请返回数组中第 k 个最大的元素。

请注意，你需要找的是数组排序后的第 k 个最大的元素，而不是第 k 个不同的元素。
你必须设计并实现时间复杂度为 O(n) 的算法解决此问题。

```java
输入: [3,2,1,5,6,4], k = 2
输出: 5
```
 */
public class Solution074 {
    public static void main(String[] args) {
        int[] nums = {3, 2, 1, 5, 6, 4};
        int k = 2;
        System.out.println(findKthLargest(nums, k));
    }

    public static int findKthLargest(int[] nums, int k) {
        // 使用小顶堆，用于维护前 k 大的元素
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // 先将前 k 个元素加入堆中，建立一个大小为 k 的最小堆
        for (int i = 0; i < k; i++) {
            pq.offer(nums[i]);
        }

        // 遍历数组剩余元素，确保堆中始终保留 k 个最大的元素
        for (int i = k; i < nums.length; i++) {
            if (nums[i] > pq.peek()) { // 只有当前元素比堆顶元素大时，才进行替换
                pq.poll(); // 最小的元素弹出堆顶
                pq.offer(nums[i]); // 插入新元素，保证堆中始终有 k 个最大的元素
            }
        }

        // 堆顶元素就是整个数组中第 k 大的元素
        return pq.peek();
    }
}
