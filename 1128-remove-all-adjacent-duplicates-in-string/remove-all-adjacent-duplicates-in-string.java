class Solution {
    public String removeDuplicates(String s) {
        StringBuilder st=new StringBuilder();
        for(char c:s.toCharArray()){
            int h=st.length();
            if(h>0&&c==st.charAt(h-1)){
                st.deleteCharAt(h-1);
            }
            else st.append(c);
        }
        return st.toString();
    }
}