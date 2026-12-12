class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int best_ending = nums[0];
        int ans = nums[0];

        for(int i=1; i<n; i++){
            int first = best_ending + nums[i];
            int second = nums[i];
            best_ending = Math.max(first, second);
            ans = Math.max(best_ending, ans);
        }
        return ans;
    }
}