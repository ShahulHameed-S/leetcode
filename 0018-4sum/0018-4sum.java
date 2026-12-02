class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for (int a = 0; a < nums.length - 3; a++) {
            if (a > 0 && nums[a] == nums[a - 1]) {
                continue;
            }
            for (int b = a + 1; b < nums.length - 2; b++) {
                if (b > a + 1 && nums[b] == nums[b - 1]) {
                    continue;
                }
                int j = b + 1;
                int k = nums.length - 1;
                while (j < k) {
                    long total = (long) nums[a] + nums[b] + nums[j] + nums[k];
                    if (total > target) {
                        k--;
                    } else if (total < target) {
                        j++;
                    } else {
                        res.add(Arrays.asList(nums[a], nums[b], nums[j], nums[k]));
                        j++;
                        while (nums[j] == nums[j - 1] && j < k) {
                            j++;
                        }
                    }
                }
            }
        }
        return res;
    }
}
