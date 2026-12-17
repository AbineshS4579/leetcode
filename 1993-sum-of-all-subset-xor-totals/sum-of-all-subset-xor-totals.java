class Solution {
    public int subsetXORSum(int[] nums) {
        int s=0;
        for(int i=0;i<nums.length;i++){
            s|=nums[i];
        }
        
       return s*(1<<nums.length-1);
    }
}