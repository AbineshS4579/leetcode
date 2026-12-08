class Solution {
    public static long gcd(long a,long b){
        while(b!=0){
            long t=b;
            b=a%b;
            a=t;
        }
        return a;
    }
    public static long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }
    public int maxLength(int[] nums) {
        int m=1;
        for(int j=0;j<nums.length;j++){
        long r=nums[j],l=nums[j],p=nums[j];
        for(int i=j;i<nums.length;i++){
          if(i!=j) { r=gcd(r,nums[i]);
            l=lcm(l,nums[i]);
            p*=nums[i];}
        if(p==r*l){
            m=Math.max(m,i-j+1);
        }
        }
        }
        return m;
    }
}