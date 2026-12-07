class Solution {
    public String digitSum(String s, int k) {
        int t=0;
       while(s.length()>k){
       String f="";
       for(int i=0;i<s.length();i+=k){
        String g=s.substring(i,Math.min(i+k,s.length()));
        t=0;
        for(char c:g.toCharArray()){
             t+=c-'0';
        }
        f+=String.valueOf(t);
       }
       s=f; 
        
       }
       return s;
    }
}