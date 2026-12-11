class Solution {
    public String minWindow(String s, String t) {
        int low = 0;
        int high =0;
        int res= Integer.MAX_VALUE;
        int start =0;
        int [] have = new int [256];  //s
        int[] needed = new int[256];  //t

        //t ke sab elements le lenge phele 
        for(int i= 0; i<t.length();i++){
            needed[t.charAt(i)]++;
        }

        for(high = 0; high < s.length(); high++){
            have[s.charAt(high)]++;

            while(sahi(have,needed)){
                int len = high - low + 1;
                if(res > len ){
                    res = len;
                    start = low;
                }
                have[s.charAt(low)]--;
                low++;
            }
            
        }
        if(res == Integer.MAX_VALUE){
                return "";
            }
        return s.substring(start, start+res);


    }

    public static boolean sahi(int[] have, int[] needed){
        for(int i =0; i< 256; i++){
            if(have[i]  < needed[i]){
                return false;
            }
        }
        return true;
    }
}