class Solution {
    public int maxArea(int[] height) {
        int i =0;
        int j = height.length-1;
        int maxArea = Integer.MIN_VALUE;
    
       while(i < j){
        int widht =  j - i;
        int small = Math.min(height[i] ,height[j]);
        int area = widht * small;

        if(area > maxArea){
            maxArea = area;
        }

        if(height[i] < height[j]){
            i++;
        }else {
            j--;
        }
       }
       return maxArea;
    }
}