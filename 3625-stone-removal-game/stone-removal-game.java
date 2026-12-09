class Solution {
    public boolean canAliceWin(int n) {
        int k=10,c=1;
        while(n>=k){
            n-=k--;
            c++;
        }
        return c%2==0;
    }
}