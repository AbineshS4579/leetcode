class Solution {
    int sum=0;
    void back(int a[],int i,int x){
        if(i==a.length){
            sum+=x;
            return;
        }
        back(a,i+1,x^a[i]);
        back(a,i+1,x);

    }
    public int subsetXORSum(int[] nums) {
        back(nums,0,0);
        return sum;
    //     int s=0;
    //     for(int i=0;i<nums.length;i++){
    //         s|=nums[i];
    //     }
        
    //    return s*(1<<nums.length-1);
    }
}