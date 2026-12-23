class Solution {
    public long appealSum(String s) {
        int last[] = new int[26];
        int n = s.length();
        Arrays.fill(last, -1);
        long result = 0;
         for(int  i=0; i<n; i++){
 int ch = s.charAt(i)-'a';
 long leftstart = i- last[ch];
 long rightend = n-i;
 result+= leftstart*rightend;
 last[ch]= i;
         }
         return result;
    }
}