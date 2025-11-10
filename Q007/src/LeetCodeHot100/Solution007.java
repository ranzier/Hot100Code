package LeetCodeHot100;

/*

给定 n 个非负整数表示每个宽度为 1 的柱子的高度图，计算按此排列的柱子，下雨之后能接多少雨水。

输入：height = [0,1,0,2,1,0,1,3,2,1,2,1]
输出：6
解释：上面是由数组 [0,1,0,2,1,0,1,3,2,1,2,1] 表示的高度图，在这种情况下，可以接 6 个单位的雨水（蓝色部分表示雨水）。
 */

public class Solution007 {
    public static void main(String[] args) {
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.println(trap(height));
        System.out.println(trap2(height));

    }

    public static int trap(int[] height) {
        if(height==null||height.length==0)
            return 0;

        int sumOfWater = 0;

        for(int i=0; i<height.length; i++){
            int left=0;
            int right=height.length-1;
            int leftMax = height[i];
            int rightMax = height[i];
            //找到左边最高的柱子
            while(left<i){
                if(height[left]>leftMax){
                    leftMax = height[left];
                }
                left++;
            }
            //找到右边最高的柱子
            while(right>i){
                if(height[right]>rightMax){
                    rightMax = height[right];
                }
                right--;
            }

          if(leftMax==height[i]||rightMax==height[i]){
              continue;
          }
          if(leftMax<rightMax){
              sumOfWater +=leftMax-height[i];
          }else{
              sumOfWater +=rightMax-height[i];
          }
        }

        return sumOfWater;
    }

    public static int trap2(int[] height) {
        if (height == null || height.length == 0) return 0;

        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        // 计算 leftMax 数组
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        // 计算 rightMax 数组
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        // 计算雨水总量
        int sumOfWater = 0;
        for (int i = 0; i < n; i++) {
            sumOfWater += Math.min(leftMax[i], rightMax[i]) - height[i];
        }

        return sumOfWater;
    }

}
