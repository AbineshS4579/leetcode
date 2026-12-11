class Solution {
    public int minimumAverageDifference(int[] nums) {
        // int m=Integer.MAX_VALUE,k=0;
        // for(int i=0;i<nums.length;i++){
        //     int f=0,l=0;
        //     for(int j=0;j<i+1;j++){
        //         f+=nums[j];
        //     }
        //     for(int j=i+1;j<nums.length;j++){
        //         l+=nums[j];
        //     }

        //       int p=Math.abs((f/(i+1))-((i==nums.length-1)?0:(l/(nums.length-i-1))));
        //         if(m>p){
        //             m=p;
        //             k=i;
        //         }
        // }
        // return k;
        // int t=0;
        // for(int i:nums)t+=i;
        // int m=Integer.MAX_VALUE,k=0,f=0;
        // for(int i=0;i<nums.length;i++){
        //     f+=nums[i];
        //     int l=t-f;
        //     int p=Math.abs((f/(i+1))-((i==nums.length-1)?0:(l/(nums.length-i-1))));
        //     if(m>p){
        //         m=p;
        //         k=i;
        //     }
        // }
        // return k;
         long t = 0;
        for (int i : nums) t += i;

        long m = Long.MAX_VALUE, f = 0;
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            f += nums[i];

            long l = t - f;

            long p = Math.abs((f / (i + 1)) -
                ((i == nums.length - 1) ? 0 : l / (nums.length - i - 1)));

            if (m > p) {
                m = p;
                k = i;
            }
        }
        return k;
    }
}