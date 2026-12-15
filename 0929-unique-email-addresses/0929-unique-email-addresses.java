    class Solution {
        public int numUniqueEmails(String[] emails) {
            HashSet<String>set=new HashSet<>();
            for(String i:emails){
                String[] part=i.split("@");
                String[] local=part[0].split("\\+");
                String clean = local[0].replace(".","");
                set.add(clean+"@"+part[1]);
            }
            return set.size();
        }
    }