class Solution {
    public String defangIPaddr(String address) {
        //return address.replace(".","[.]");
        StringBuilder s=new StringBuilder();
        for(char i:address.toCharArray()){
            if(i=='.'){
                s.append("[.]");
            }
            else{
                s.append(i);
            }
        }return s.toString();
    }
}