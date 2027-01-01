class Solution {
    public String makeGood(String s) {
      StringBuilder rs = new StringBuilder();
      for(char ch:s.toCharArray()){
        if(rs.length()>0 && 
        (ch+32==rs.charAt(rs.length()-1)||
        ch-32==rs.charAt(rs.length()-1))){
            rs.deleteCharAt(rs.length()-1);
        }else{
            rs.append(ch);
        }
      }  
      return rs.toString();
    }
}