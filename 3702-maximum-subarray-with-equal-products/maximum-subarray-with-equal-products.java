// // class Solution {
// //     public static long gcd(long a,long b){
// //         while(b!=0){
// //             long t=b;
// //             b=a%b;
// //             a=t;
// //         }
// //         return a;
// //     }
// //     public static long lcm(long a,long b){
// //         return (a/gcd(a,b))*b;
// //     }
// //     public int maxLength(int[] nums) {
// //         int m=1;
// //         for(int j=0;j<nums.length;j++){
// //         long r=nums[j],l=nums[j],p=nums[j];
// //         for(int i=j;i<nums.length;i++){
// //           if(i!=j) { r=gcd(r,nums[i]);
// //             l=lcm(l,nums[i]);
// //             p*=nums[i];}
// //         if(p==r*l){
// //             m=Math.max(m,i-j+1);
// //         }
// //         }
// //         }
// //         return m;
// //     }
// // }
// class Solution {
//     public int maxLength(int[] nums) {
//         final int[] MASKS = {0, 0, 1, 2, 1, 4, 3, 8, 1, 2, 5};

//         int res = Math.min(nums.length, 2);
//         int window_mask = 0;
//         int start = 0;

//         for (int end = 0; end < nums.length; end++) {
//             int m = MASKS[nums[end]];

//             while ((window_mask & m) != 0) {
//                 window_mask ^= MASKS[nums[start]];
//                 start++;
//             }

//             window_mask |= m;

//             int curr_len = end - start + 1;
//             if (curr_len > res) {
//                 res = curr_len;
//             }
//         }

//         return res;
//     }
// }
class Solution {
    public static int compute(int a,int b){
        if(a==0)return b;
        return compute(b%a,a);
    }
    public int maxLength(int[] nums) {
        int max=1;
        for(int i=0;i<nums.length;i++){
            if(max>nums.length-i)break;
            int prod=nums[i];
            int gcd=nums[i];
            int lcm=nums[i];
            for(int j=i+1;j<nums.length;j++){
                prod*=nums[j];
                gcd=compute(gcd,nums[j]);
                int now=compute(lcm,nums[j]);
                lcm=(lcm*nums[j])/now;
                if(prod==lcm*gcd)max=Math.max(max,j-i+1);
            }
        }
        return max;
    }
}