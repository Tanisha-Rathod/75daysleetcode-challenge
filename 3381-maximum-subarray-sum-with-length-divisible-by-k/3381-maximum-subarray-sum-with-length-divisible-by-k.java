class Solution {
    public long maxSubarraySum(int[] nums, int k) {
        int n = nums.length;
        long pre[] = new long[n];
        pre[0] = nums[0];
         for(int i=1; i<n; i++){
            pre[i] = pre[i-1]+nums[i];
         }

// long result = Integer.MIN_VALUE;

        long result = Long.MIN_VALUE;

for(int start=0; start<k; start++){
    int i = start;
long  currsum = 0;
    while(i<n && i+k-1<n){
        int j = i+k-1;
long subsum = pre[j]- (i>0?pre[i-1]:0);
currsum = Math.max(subsum, currsum+subsum);
result = Math.max(result, currsum);
i+=k;
    }
}return result;
    }
}