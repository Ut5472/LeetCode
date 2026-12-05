class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int[] s1Freq = new int[26];
        int s1n = s1.length();
        //sliding window size
        for(int i=0;i<s1n;i++){
            s1Freq[s1.charAt(i)-'a']++;
        }
        int[] slidingFreq = new int[26];
        for(int i=0;i<s1n;i++){
            slidingFreq[s2.charAt(i)-'a']++;
        }
        for(int i=s1n;i<s2.length();i++){
            if(Arrays.equals(slidingFreq,s1Freq)){
                return true;
            }
            slidingFreq[s2.charAt(i)-'a']++;
            slidingFreq[s2.charAt(i-s1n)-'a']--;
        }
        if(Arrays.equals(slidingFreq,s1Freq)){
            return true;
        }
        else{
            return false;
        }
    }
}