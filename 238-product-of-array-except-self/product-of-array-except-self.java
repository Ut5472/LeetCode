class Solution {
    public int[] productExceptSelf(int[] nums) {
        int mul = 1;
        int nonZeroMul = 1;
        int zeroCount = 0;
        for(int i=0;i<nums.length;i++){
            mul = mul * nums[i];
            if(nums[i]!=0){
                nonZeroMul = nonZeroMul * nums[i];
            }
            if(nums[i]==0){
                zeroCount++;
                if(zeroCount==2){
                    break;
                }
            }
        }
        int[] answer = new int[nums.length];
        if(zeroCount>1){
            Arrays.fill(answer,0);
            return answer;
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                answer[i] = nonZeroMul;
            }else{
                answer[i] = mul/nums[i];
            }
        }
        return answer;
    }
}