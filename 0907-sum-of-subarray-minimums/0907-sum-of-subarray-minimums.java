class Solution {
private int []getnsl(int[]arr, int n){
    int result[] = new int[n];
    Stack<Integer>s = new Stack<>();
for(int i=0; i<n; i++){
    while(!s.isEmpty()&& arr[s.peek()]>arr[i]){
        s.pop();
    }
    result[i] = s.isEmpty()?-1:s.peek();
    s.push(i);
}return result;

}

private int[] getnsr(int[]arr, int n){
    int result[] = new int[n];
    Stack<Integer>s = new Stack<>();
for(int i=n-1; i>=0; i--){
    while(!s.isEmpty()&& arr[s.peek()]>=arr[i]){
        s.pop();
    }
    result[i] = s.isEmpty()?n:s.peek();
    s.push(i);
}return result;

}


    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        int []nsl = getnsl(arr,n);
        int []nsr = getnsr(arr,n);
        long sum = 0;
        // long m = 10000007;
        long m = 1000000007;
        for(int i=0; i<n ; i++){
            long d1 = i-nsl[i];
            long d2 = nsr[i]-i;
            long totalsubmin = d1*d2;
            long totalwaysofsubarray = totalsubmin *arr[i];
        
 sum = (sum+totalwaysofsubarray )%m;
        }
        return (int)sum;
    }
}