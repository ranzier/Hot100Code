package LeetCodeHot100;

// 两数之和
        /*给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。
        你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
        你可以按任意顺序返回答案。*/

import java.util.HashMap;
import java.util.Map;

public class Solution001 {
    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = solution(nums, target);
        System.out.println(result[0] + " " + result[1]);

        int[] result2 = solution2(nums, target);
        System.out.println(result2[0] + " " + result2[1]);

    }

    public static int[] solution(int[] nums, int target) {
        int[] result = new int[2];
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }

    public static int[] solution2(int[] nums, int target) {
        // 创建一个 HashMap，用于存储数组元素的值和它们的索引
        Map<Integer, Integer> map = new HashMap<>();
        // 遍历数组
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i]; // 计算当前数字所需的“补数”
            // 如果 map 中已经存储了这个“补数”，说明找到了目标的两数之和
            if (map.containsKey(complement)) {
                // 返回这两个数的索引
                return new int[]{map.get(complement), i};
            }
            // 否则，将当前数字及其索引存入 map，以便后续查找
            map.put(nums[i], i);
        }
        // 如果遍历完数组都没有找到符合条件的两个数，则返回空数组
        return new int[0];
    }
}
