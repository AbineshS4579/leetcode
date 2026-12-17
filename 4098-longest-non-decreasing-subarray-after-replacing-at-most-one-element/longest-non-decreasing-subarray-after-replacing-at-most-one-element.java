class Solution {
    public int longestSubarray(int[] nums) {
        // int c=1,m=1,n=1,a[]=nums.clone();
        // for(int i=0;i<nums.length-1;i++){
        //     if(nums[i]>nums[i+1]){
        //         nums[i+1]=nums[i];
        //         break;
        //     }
        // }
        // for(int i=0;i<nums.length-1;i++){
        //     if(nums[i]<=nums[i+1])c++;
        //     else c=1;
        //     m=Math.max(m,c);
        // }
        // for(int i=0;i<a.length-1;i++){
        //     if(a[i]>a[i+1]){
        //         a[i]=a[i+1];
        //         break;
        //     }
        // }
        // c=1;
        // for(int i=0;i<a.length-1;i++){
        //     if(a[i]<=a[i+1])c++;
        //     else c=1;
        //     n=Math.max(n,c);
        // }
        // return Math.max(m,n);
        int n=nums.length;
        if(n<=1)return n;
        int l[]=new int[n],r[]=new int[n];
        l[0]=1;
        r[n-1]=1;
        for(int i=1;i<n;i++){
            if(nums[i]>=nums[i-1]){
                l[i]=l[i-1]+1;
            }else l[i]=1;
        }
        for(int i=n-2;i>=0;i--){
            if(nums[i]<=nums[i+1]){
                r[i]=r[i+1]+1;
            }else r[i]=1;
        }
        int ans=1;
        for(int i=0;i<n;i++){
            int le=(i>0?l[i-1]:0);
            int ri=(i<n-1?r[i+1]:0);
            ans=Math.max(ans,Math.max(le,ri)+1);
            if(i==0||i==n-1||nums[i-1]<=nums[i+1]){
                ans=Math.max(ans,ri+le+1);
            }
        }
        return ans;
    }
}