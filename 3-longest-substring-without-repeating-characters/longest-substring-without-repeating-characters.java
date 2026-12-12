class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> g=new HashSet<>();
        int l=0,m=0;
        for(int i=0;i<s.length();i++){
            while(g.contains(s.charAt(i))){
                g.remove(s.charAt(l));
                l++;
            }
            g.add(s.charAt(i));
            m=Math.max(m,(i-l)+1);
        } 
        return m;
    }
}