class Solution {
    public int[] findErrorNums(int[] arr) {
        int[] nums = new int[2];
        int n = arr.length;
        int i =0;
        while(i<n){
            int idx = arr[i]-1;
            if(arr[i] == i+1 || arr[idx] == arr[i]) i++;
            else{
                swap(arr,i,idx);
            }
        }
        for(i=0; i<n;i++){
            if(arr[i] != i+1){
                nums[0] = arr[i]; 
                nums[1] = i+1;
            }
        }
        return nums;
    }
    public void swap(int [] nums, int idx, int i){
        int temp = nums[i];
        nums[i] = nums[idx];
        nums[idx] = temp;
    }
}