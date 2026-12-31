class Solution {
    public int findCenter(int[][] edges) {
    //o(1) tc sc
    int first[]  = edges[0];
    int second [] = edges[1];
    if(first[0]==second[0]|| second[1]==first[0]){
        return first[0];
    }  
        return first[1];
    }
}