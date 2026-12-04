class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0;
        int maxL = 0;
        int n = s.length();
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'A']++;
            int hF = 1;
            for(int j=0;j<26;j++){
                hF = Math.max(hF,freq[j]);
            }
            if((i - left + 1) - hF > k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            maxL = Math.max(maxL,i-left+1);
            
        }
        return maxL;
    }
}