class Solution {
    public String replaceDigits(String s) {
        String t="";
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                int add=c-'0';
                t+=(char)((int)(s.charAt(i-1))+add);
                continue;
            }
            t+=c;
        }
        return t;
    }
}