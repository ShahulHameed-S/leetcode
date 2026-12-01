class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> m=new LinkedHashMap<>();
        for(String s:strs){
            TreeMap<Character,Integer>map=new TreeMap<>();
            for(char ch:s.toCharArray()){
                map.merge(ch,1,Integer::sum);
            }
            StringBuilder ss=new StringBuilder();
            for(Map.Entry<Character,Integer> entry:map.entrySet()){
                ss.append(entry.getKey());
                ss.append(entry.getValue());
            }
            m.putIfAbsent(ss.toString(),new ArrayList<>());
            m.get(ss.toString()).add(s);
        }
        return new ArrayList<>(m.values());
    }
}