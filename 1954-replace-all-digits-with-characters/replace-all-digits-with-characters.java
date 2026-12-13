class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for(int i=0;i<n-1;i=i+2){
            sb.append(s.charAt(i));
            sb.append((char)(s.charAt(i)+(s.charAt(i+1)-'0')));
        }
        if(n % 2 == 1){
            sb.append(s.charAt(n-1));
        }
        return sb.toString();
    }
}