class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for(int i=0;i<nums.length-2;i++){
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int val = nums[i];
            int left = i+1;
            int right = nums.length-1;
            //val = val * -1;
            while(left < right){
                int sum2 = nums[left] + nums[right] + val;
                if( sum2 ==0){
                    List<Integer> internal = new ArrayList<>();
                    internal.add(nums[i]);
                    internal.add(nums[left]);
                    internal.add(nums[right]);
                    ans.add(internal);
                    right--;
                    left++;
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    
                }else if( sum2>0){
                    right--;
                }else{
                    left++;
                }
            }
        }
        return ans;
    }
}