class Solution {
    boolean isBalanced(int[] freq){
        int common =0;
        for(int f:freq){
            if(f==0)continue;
if(common==0){
    common = f;

} else if
    (f!=common){
        return false;
    }
}

        return true;
    }
    public int longestBalanced(String s) {
        int maxlen =0;
        int n = s.length();
        for(int i=0; i<n; i++){
            int freq[] = new int[26];
            for(int j=i; j<n;j++){
                freq[s.charAt(j)-'a']++;
                if(isBalanced(freq)){
                    maxlen = Math.max(maxlen, j-i+1);
                }
            }
        }
        return maxlen;
    }
}