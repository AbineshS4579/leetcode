class Solution {
    int count(String s){
        int t=0;
        for(char c:s.toCharArray()){
            if(c=='1')t++;
        }
        return t;
    }
    public int maxScore(String s) {
        int m=0;
        for(int i=0;i<s.length()-1;i++){
            int l=count(s.substring(0,i+1));
            int r=count(s.substring(i+1,s.length()));
            m=Math.max(m,(i+1-l)+r);
        }
        return m;
    }
}