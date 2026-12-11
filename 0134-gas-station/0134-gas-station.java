class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totgas = 0;
        int totcost = 0;
        int res = 0;
        int tot=0;
        for (int i = 0; i < gas.length; i++) {
            totgas += gas[i];
            totcost += cost[i];
            tot+= gas[i] - cost[i];
            if (tot < 0) {
                res = i + 1;
                tot = 0;
            }
            
        }
        if (totgas < totcost) {
                return -1;
            }
        return res;
    }
}