class Solution {
    static int count;
    public int reversePairs(int[] arr) {
        count =0;
        mergesort(arr);
        return count;
    }
    public static void inversion(int[] a, int[] b){
        int i=0, j=0;
        while(i<a.length && j<b.length){
            if((long)a[i] > (long)2*(long)b[j]){
                count += (a.length-i);
                j++;
            }
            else{
                i++;
            }
        }
    }
    public static void mergesort(int[] arr){
            int n= arr.length;
            //Base case - khali ek hi element hua toh woh already sorted h
            if(n==1) return;

            //Step 1 - Create two empty array
            int[] a = new int[n/2];
            int[] b = new int [n-n/2];

            //Step 2 - Copy paste array into a and b
            int idx =0;
            for(int i=0; i<a.length;i++){
                a[i] = arr[idx++];
            }
            for (int i=0; i<b.length;i++){
                b[i] = arr[idx++];
            }

            //Step 3 - Magic

            mergesort(a);
            mergesort(b);

            inversion(a,b);

            //Step 4 - Merge a and b into array
            merge(a,b,arr);
     }
        public static void merge(int[] a, int[] b, int[] c){
            int i=0, j=0, k=0;
            while(i<a.length && j<b.length){
                if(a[i]<=b[j]){
                    c[k++] = a[i++];
                }
                else{ //  a[i] > b[j]
                c[k++] = b[j++];
                }
            }
            while(i<a.length){
                c[k++]=a[i++];
            }
            while(j<b.length){
                c[k++]=b[j++];
            }
        }
}