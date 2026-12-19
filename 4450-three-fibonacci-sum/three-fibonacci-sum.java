class Solution {
    public boolean threeFibonacciSum(int n) {
        int f=0,l=1,k=1;
        while(true){
            int sum=f+l+k;
            if(sum==n)return true;
            if(sum>n)return false;
            f=l;
            l=k;
            k=f+l;
        }
        
    }
}