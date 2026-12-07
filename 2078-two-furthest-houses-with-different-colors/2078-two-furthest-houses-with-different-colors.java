class Solution {
    public int maxDistance(int[] colors) {
        int max = 0;
        int n = colors.length;
        
        for(int i=0; i<n; i++){
            for(int j =1; j<n; j++){
                if(colors[i]!=colors[j]){
                    max = Math.max(max, Math.abs(i-j));
                }

            }
        }
        return max;
    }
}