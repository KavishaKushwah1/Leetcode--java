class Solution {
    int find(int[] a ){
        int max =-1;
        for(int i=0;i<26;i++){
            max = Math.max(max, a[i]);
        }
        return max;
    }
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int low=0;
        int res=0;
        int n = s.length();

        for(int high=0; high<n; high++){
            freq[s.charAt(high)-'A']++;
            int max = find(freq);
            int len = high-low+1;
            int diff = Math.abs(max-len);
            while(diff>k){
                freq[s.charAt(low)-'A']--;
                low++;
                max = find(freq);
                len = high-low+1;
                diff = max-len;
            }
            len = high-low+1;
            res = Math.max(res, len);
        }
        return res;
    }
}