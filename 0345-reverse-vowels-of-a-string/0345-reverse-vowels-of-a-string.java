class Solution {
    public String reverseVowels(String s) {
        int s1 = 0;
        int e = s.length() - 1;
        String v = "aeiouAEIOU";
        char[] word = s.toCharArray();
        while (s1 < e) {
            while (s1 < e && v.indexOf(word[s1]) == -1) {
                s1++;
            }
            while (s1 < e && v.indexOf(word[e]) == -1) {
                e--;
            }
            char temp = word[s1];
            word[s1] = word[e];
            word[e] = temp;
            s1++;
            e--;
        }
        String ans=new String(word);
        return ans;
    }
}