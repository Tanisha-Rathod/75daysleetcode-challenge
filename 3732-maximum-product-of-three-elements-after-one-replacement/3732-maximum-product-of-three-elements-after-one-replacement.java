class Solution {
       public long maxProduct(int nums[]){
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;

        
        
for(int i =0; i<nums.length;i++){
int abs = Math.abs(nums[i]);
if(abs>max1){
    max2 = max1;
    max1=abs;
    

}else if(abs>max2){
    max2 = abs;
}

}
return 1L * max1*max2*100000;

       } 
    
}