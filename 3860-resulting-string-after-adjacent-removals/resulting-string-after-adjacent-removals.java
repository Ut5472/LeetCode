class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        int n = s.length();
        for(int i=0;i<n;i++){
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
                continue;
            }
            char c = stack.peek();
            char l = (char) (c-1);
            if(c=='a'){
                l='z';
            }
            char r = (char) (c+1);
            if(c=='z'){
                r = 'a';
            }
            if(s.charAt(i) == l || s.charAt(i) == r){
                stack.pop();
            }else{
                stack.push(s.charAt(i));
            }
        }
       //
       System.out.println(stack.size());
        StringBuilder sb = new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}