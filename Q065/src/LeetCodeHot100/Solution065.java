package LeetCodeHot100;
/*
给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。

如果数组中不存在目标值 target，返回 [-1, -1]。
你必须设计并实现时间复杂度为 O(log n) 的算法解决此问题。

```java
输入：nums = [5,7,7,8,8,10], target = 8
输出：[3,4]
```
 */
public class Solution065 {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7,8,9};
        int target = 9;

        int[] res = searchRange(nums,target);
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i]);
        }
    }

    public static int[] searchRange(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return new int[]{-1, -1};
        }

        int first = findFirstPosition(nums, target);
        if (first == -1) {
            return new int[]{-1, -1};
        }
        int last = findLastPosition(nums, target);

        return new int[]{first, last};
    }

    //二分查找第一个位置
    private static int findFirstPosition(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;  // 不断收缩右边界，直到找到最左的target
            }
        }

        if (left < nums.length && nums[left] == target) {
            return left;
        }
        return -1;
    }

    //二分查找最后一个位置
    private static int findLastPosition(int[] nums, int target) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;  // 不断收缩左边界，直到找到最右的target
            }
        }

        if (right >= 0 && nums[right] == target) {
            return right;
        }
        return -1;
    }

}
