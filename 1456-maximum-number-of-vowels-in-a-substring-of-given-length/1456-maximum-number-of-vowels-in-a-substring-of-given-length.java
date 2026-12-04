class Solution {
    public int maxVowels(String s, int k) {
        Set<Character>v=Set.of('a','e','i','o','u');
        int c=0;
        for(int i=0;i<k;i++){
            if(v.contains(s.charAt(i))){
                c++;
            }
        }
        int max=c;
        for(int i=k;i<s.length();i++){
            if(v.contains(s.charAt(i))){
                c++;
            }
            if(v.contains(s.charAt(i-k))){
                c--;
            }
            max=Math.max(max,c);
        }
        return max;
    }
}