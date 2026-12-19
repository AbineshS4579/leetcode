class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int f=0,l=0;
        for(int i=0;i<words.length&&l<s.length();i++){
            l+=words[i].length();
            if(l>s.length())return false;
            String ft=s.substring(f,l);
            if(!ft.equals(words[i])){
                return false;
            }
            f=l;
            if(l==s.length())return true;
        }
        return false;
    }
}