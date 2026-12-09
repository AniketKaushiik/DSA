class Solution {
    public int characterReplacement(String s, int k) {
        int low = 0;
        int high = 0;
        int[] freq = new int[256];
        int max_freq =0;
        int window_size=0;
        int len =0;
        int res =0;

        for(high =0; high < s.length(); high++){
            freq[s.charAt(high)]++;

            len = high - low +1;
            max_freq = Math.max(max_freq,freq[s.charAt(high)]);
            window_size = len - max_freq;

            while(window_size > k){
                freq[s.charAt(low)]--;
                low++;
                len = high -low +1;
                max_freq = Math.max(max_freq,freq[s.charAt(low)]);
                window_size = len - max_freq;
            }

             len = high - low +1;
             res = Math.max(res,len);

        }
        return res;
    }
}