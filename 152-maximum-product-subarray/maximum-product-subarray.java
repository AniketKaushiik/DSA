class Solution {
    public int maxProduct(int[] nums) {
        int n = nums.length;
        int max_ending = nums[0];
        int min_ending = nums[0];
        int ans = nums[0];

        for(int i =1 ; i< n; i++){
            int first = nums[i];
            int second = max_ending* nums[i];
            int third = min_ending* nums[i];

            max_ending = Math.max(first, Math.max(second,third));
            min_ending = Math.min(first, Math.min(second,third));
            
            ans = Math.max(ans, Math.max(max_ending,min_ending));
            
        }
        return ans;
    }
}