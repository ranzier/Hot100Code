package LeetCodeHot100;

/*
给定一个长度为 n 的整数数组 height 。有 n 条垂线，第 i 条线的两个端点是 (i, 0) 和 (i, height[i]) 。

找出其中的两条线，使得它们与 x 轴共同构成的容器可以容纳最多的水。

返回容器可以储存的最大水量。

说明：你不能倾斜容器。
 */

public class Solution005 {
    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
        System.out.println(maxArea2(height));
    }

    public static int maxArea(int[] height) {
        int maxWater=0;
        if(height==null||height.length==0)
            return 0;

        for(int i=0;i<height.length-1;i++){
            for(int j=i+1;j<height.length;j++){
                int currentWater = (j-i)*Math.min(height[i],height[j]);
                if(currentWater>maxWater)
                    maxWater=currentWater;
            }
        }
        return maxWater;
    }

    public static int maxArea2(int[] height) {
        int maxWater=0;
        if(height==null||height.length==0)
            return 0;

        int left=0,right=height.length-1;

        while(left<right){
            int currentWater = (right-left)*Math.min(height[left],height[right]);
            if(currentWater>maxWater)
                maxWater=currentWater;

            if(height[left]<height[right])
                left++;
            else right--;
        }

        return maxWater;
    }
}
