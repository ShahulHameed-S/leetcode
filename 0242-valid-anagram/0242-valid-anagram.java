class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        Map<Character,Integer>map1=new HashMap<>();
        Map<Character,Integer>map2=new HashMap<>();
        for(char ch:s.toCharArray()){
            map1.merge(ch,1,Integer::sum);
        }
        for(char ch:t.toCharArray()){
            map2.merge(ch,1,Integer::sum);
        }
        return map1.equals(map2);
    }
}