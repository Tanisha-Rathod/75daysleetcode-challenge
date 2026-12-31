class Solution {
    public String decodeString(String s) {
        Stack<String>st = new Stack<>();
        int currnum = 0;
        String currstring = "";
        for(char c:s.toCharArray()){
if(c=='['){
    st.push(currstring);
    st.push(String.valueOf(currnum));
    currnum =0;
    currstring = "";
}

            else if (c == ']') {
                int num = Integer.parseInt(st.pop());
                String prevString = st.pop();

                currstring = prevString + currstring.repeat(num);
            }


else if (Character.isDigit(c)){
currnum = currnum * 10 + (c - '0');
}else{
    currstring+=c;
}
        }
        return currstring;
    }
}