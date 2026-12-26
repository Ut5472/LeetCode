class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> bulbOn = new TreeSet<>();
        for(int i=0;i<bulbs.size();i++){
            if(bulbOn.contains(bulbs.get(i))){
                bulbOn.remove(bulbs.get(i));
            }else{
                bulbOn.add(bulbs.get(i));
            }
        }
        List<Integer> ret = new ArrayList<>();
        for(int key:bulbOn){
            ret.add(key);
        }
        return ret;
    }
}