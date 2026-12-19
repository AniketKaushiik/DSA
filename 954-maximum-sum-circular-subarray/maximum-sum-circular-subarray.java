
class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int res = nums[0];
        int sum = nums[0];
        int neg = nums[0];
        int max_sum = nums[0];
        int min_sum = nums[0];
        int total = nums[0];

        for(int i = 1; i < n; i++) {
            total += nums[i];

            int first = sum + nums[i];
            int second = nums[i];
            sum = Math.max(first, second);
            max_sum = Math.max(sum, max_sum);

            int third = neg + nums[i];
            int fourth = nums[i];
            neg = Math.min(third, fourth);
            min_sum = Math.min(neg, min_sum);
        }

        if(max_sum < 0) {
            return max_sum;
        }

        int array = total - min_sum;
        res = Math.max(max_sum, array);

        return res;
    }
}
