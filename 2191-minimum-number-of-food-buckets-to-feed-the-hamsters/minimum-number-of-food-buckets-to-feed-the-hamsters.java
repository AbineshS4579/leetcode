class Solution {
    public int minimumBuckets(String hamsters) {
        char a[]=hamsters.toCharArray();
        int c=0;
        for(int i=0;i<hamsters.length();i++){
            if(a[i]=='H'){
            if(i>0&&a[i-1]=='f'){
                continue;
            }
            if(i<a.length-1&&a[i+1]=='.'){
                a[i+1]='f';
                c++;

            }
            else if(i>0&&a[i-1]=='.'){
                a[i-1]='f';
                c++;
            }
            else return -1;
            }
        }
        return c;
    }
}