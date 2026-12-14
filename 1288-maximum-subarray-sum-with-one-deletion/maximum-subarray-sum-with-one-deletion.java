class Solution {
    public int maximumSum(int[] arr) {
        int n = arr.length;
        int res = arr[0];
        int no_delete = arr[0]; 
        int one_delete = 0;

        for(int i=1;i<n;i++){
            int prev_no_delete = no_delete;
            int prev_one_delete = one_delete;
            int first = no_delete + arr[i];
            int second = arr[i];
            no_delete = Math.max(first,second);

            one_delete = Math.max(prev_one_delete + arr[i], prev_no_delete);
            res = Math.max(res,Math.max(no_delete, one_delete));
        }
        return res;
    }
}