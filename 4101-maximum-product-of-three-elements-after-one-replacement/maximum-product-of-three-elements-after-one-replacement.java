class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                nums[i] = nums[i]*-1;
            }
            if(nums[i]>=largest){
                second = largest;
                largest = nums[i];
            }else if(nums[i]<largest && nums[i]>second){
                second = nums[i];
            }
        }
        System.out.println(largest);
        System.out.println(second);
        return 100000L*largest*second;
    }
}