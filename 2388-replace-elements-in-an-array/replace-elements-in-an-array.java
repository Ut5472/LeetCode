class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            if(map.containsKey(operations[i][0])){
                int index = map.get(operations[i][0]);
                nums[index] = operations[i][1];
                map.put(operations[i][1],index);
            }
        }
        return nums;
    }
}