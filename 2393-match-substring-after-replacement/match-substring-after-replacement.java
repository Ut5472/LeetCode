class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        Map<Character,Set<Character>> mappingsmap = new HashMap<>();
        for(int i=0;i<sub.length();i++){
            if(!mappingsmap.containsKey(sub.charAt(i))){
                mappingsmap.put(sub.charAt(i),new HashSet<>(Set.of(sub.charAt(i))));
            }
        }
        for(int i=0;i<mappings.length;i++){
            char old = mappings[i][0];
            char newch = mappings[i][1];
            if(mappingsmap.containsKey(old)){
                mappingsmap.get(old).add(newch);
            }
        }
        System.out.println(mappingsmap);
        for(int i=0;i<s.length()-(sub.length()-1);i++){
            int len = 0;
            for(int j=0;j<sub.length();j++){
                char comp = sub.charAt(j);
                if(mappingsmap.get(comp).contains(s.charAt(i+j))){
                    len++;
                }else{
                    break;
                }
            }
            System.out.println(len);
            if(len==sub.length()){
                return true;
            }
        }
        return false;
    }
}