class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int left = 0;
        int right = n-1;
        int maxVol = Integer.MIN_VALUE;
        while(left<right){
            int length = right-left;
            int heights = Math.min(height[left],height[right]);
            int area = length*heights;
            maxVol = Math.max(area,maxVol);
            if(height[left]<height[right]){
                left++;
            }else{
                right--;
            }
        }
           return maxVol;
    }
}