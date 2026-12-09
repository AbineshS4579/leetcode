class Solution {
    public int firstMatchingIndex(String s) {
        char[] a=s.toCharArray();
        int k=Integer.MAX_VALUE;
        for(int i=0;i<a.length;i++){
            if(((a.length-1-i)<a.length)&&a[i]==a[a.length-1-i]){
                k=Math.min(k,i);
            }
        }
        if(k==Integer.MAX_VALUE)return -1;
        return k;
    }
}