class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] charFreq = new int[128];
        int left = 0;
        int maxLength = 0;
        for(int i=0;i<s.length();i++){
            while(charFreq[s.charAt(i)]>0){
                charFreq[s.charAt(left)]--;
                left++;
            }
            charFreq[s.charAt(i)]++;
            maxLength = Math.max(maxLength,i-left+1);
        }
        return maxLength;
    }
}