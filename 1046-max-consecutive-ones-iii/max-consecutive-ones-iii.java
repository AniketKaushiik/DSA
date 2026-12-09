class Solution {
    public int longestOnes(int[] nums, int k) {
        int low = 0;
        int high = 0;
        int count = 0;
        int res= 0;
        int n = nums.length;
        int len =0;

        for(high = 0; high < n; high++){
            if(nums[high]==0){
                count++;
            }
            while(count > k){
                if(nums[low]==0){
                    count--;
                }
                low++;
            }
            len = high-low+1;
            res = Math.max(res,len);
        }
        return res;
        
    }
}