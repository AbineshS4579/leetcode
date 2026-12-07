class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int m=Integer.MAX_VALUE,s=0;
        for(int i=l;i<=r;i++){
            
             s=0;
            for(int j=0;j<i;j++){
                s+=nums.get(j);
            }
            if(s>0)
                m=Math.min(s,m);
            for(int j=i;j<nums.size();j++){
                s=nums.get(j)+s-nums.get(j-i);
                if(s>0)
                m=Math.min(s,m);
            }
        }
        if(m==Integer.MAX_VALUE)return -1;
        return m;
        
    }
}