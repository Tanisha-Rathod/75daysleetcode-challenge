class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int n = nums.length;
        //for finding maxsubarray
        int currmaxsum =nums[0];
        int maxsum = nums[0];
        // for min 
        int currmin = nums[0];
        int minsum = nums[0];
        for(int i=1; i<n; i++){
            // for max
         currmaxsum = Math.max(nums[i], nums[i]+currmaxsum);
         maxsum = Math.max(maxsum, currmaxsum);

         currmin = Math.min(nums[i],  nums[i]+currmin);
         minsum = Math.min(minsum, currmin);
        }
        return Math.max(maxsum , Math.abs(minsum));
    }

}