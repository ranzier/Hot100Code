package LeetCodeHot100;
/*
整数数组 nums 按升序排列，数组中的值 互不相同 。

在传递给函数之前，nums 在预先未知的某个下标 k（0 <= k < nums.length）上进行了 旋转，使数组变为 [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]（下标 从 0 开始 计数）。例如， [0,1,2,4,5,6,7] 在下标 3 处经旋转后可能变为 [4,5,6,7,0,1,2] 。

给你 旋转后 的数组 nums 和一个整数 target ，如果 nums 中存在这个目标值 target ，则返回它的下标，否则返回 -1 。
你必须设计一个时间复杂度为 O(log n) 的算法解决此问题。

```java
输入：nums = [4,5,6,7,0,1,2], target = 0
输出：4
```
 */
public class Solution066 {
    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        System.out.println(search(nums, target));

    }

    public static int search(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // 如果中间元素就是目标值，则返回索引
            if (nums[mid] == target) {
                return mid;
            }

            // 判断左半部分是否是有序的
            if (nums[left] <= nums[mid]) {
                // 如果目标值在左半部分范围内，则缩小右边界
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else { // 否则搜索右半部分
                    left = mid + 1;
                }
            }

            // 如果右半部分是有序的
            else if (nums[left] > nums[mid]) {
                // 如果目标值在右半部分范围内，则缩小左边界
                if (target <= nums[right] && target > nums[mid]) {
                    left = mid + 1;
                } else { // 否则搜索左半部分
                    right = mid - 1;
                }
            }
        }
        return -1; // 未找到目标值，返回 -1
    }

}
