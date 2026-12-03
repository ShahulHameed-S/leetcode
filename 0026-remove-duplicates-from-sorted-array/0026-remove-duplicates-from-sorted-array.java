class Solution {
    public int removeDuplicates(int[] nums) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        for (int i : nums) {
            set.add(i);
        }
        int k = 0;
        for (int i : set) {
            nums[k] = i;
            k++;
        }
        return k;
    }
}
