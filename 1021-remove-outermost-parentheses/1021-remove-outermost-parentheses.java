class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder res=new StringBuilder();
        int b=0;
        for(char i:s.toCharArray()){
            if(i=='('){
                if(b>0){
                    res.append(i);
                }
                b++;
            }
            else{
                b--;
                if(b>0){
                    res.append(i);
                }
            }
        }
        return res.toString();
    }
}