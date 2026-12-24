class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int i =0;
        while(i<nums.length){
            if(nums[i] == i || nums[i] == n) i++;
            else{
                int idx = nums[i];
                swap(nums,i,idx);
            }
        }
        for(i=0; i<nums.length;i++){
            if(nums[i] != i) return i;
        }
        return n;
    }
    public void swap(int[] nums, int idx, int i){
        int temp = nums[i];
        nums[i] = nums[idx];
        nums[idx] = temp;
    }
}