class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n = nums.length;
        int best_positive =0;
        int best_negative = 0;
        int ans_1 =0;
        int ans_2 = 0;

        for(int i=0; i<n; i++){
            int first = nums[i] + best_positive;
            int second = nums[i];
            best_positive = Math.max(first,second);
            ans_1 =Math.max(ans_1,best_positive); 

            int third = nums[i];
            int fourth = nums[i] + best_negative;
            best_negative = Math.min(third, fourth);
            ans_2 = Math.min(ans_2,best_negative);
            
        }
        return Math.max(ans_1,Math.abs(ans_2));
    }
}