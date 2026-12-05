class Solution {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        int mid = left + (right - left)/2;
        while(left<=right && left<nums.length && right>=0){
            if(nums[mid]<target){
                left = mid + 1;
            }else if(nums[mid]>target){
                right = mid-1;
            }else{
                return mid;
            }
            mid = left + (right-left)/2;
        }
        return -1;
    }
}