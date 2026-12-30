class Solution {
    public String minRemoveToMakeValid(String s) {
        Stack<Integer> st=new Stack<>();
        StringBuilder t=new StringBuilder(s);
        for(int i=0;i<t.length();i++){
            char c=t.charAt(i);
            if(c=='('){
                st.push(i);
            }
            if(c==')'){
                if(st.isEmpty()){
                    t.deleteCharAt(i);
                    i--;
                    continue;
                }
                    st.pop();
                
            }
        }
        while(!st.isEmpty()){
            t.deleteCharAt(st.pop());
            
        }
        return t.toString();
    }
}