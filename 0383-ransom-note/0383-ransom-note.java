class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        List<Character> l=new ArrayList<>();
        for(int i=0;i<magazine.length();i++){
            l.add(magazine.charAt(i));
        }
        for(int i=0;i<ransomNote.length();i++){
            if(l.contains(ransomNote.charAt(i))){
                l.remove(Character.valueOf(ransomNote.charAt(i)));
            }
            else{
                return false;
            }
            
        }
        return true;
    }
}