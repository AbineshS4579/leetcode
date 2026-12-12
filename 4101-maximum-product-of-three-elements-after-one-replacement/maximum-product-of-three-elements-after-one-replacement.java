class Solution {
    public long maxProduct(int[] nums) {
        long t=0;
        for(int i=0;i<nums.length;i++){
            nums[i]=Math.abs(nums[i]);
        }
        Arrays.sort(nums);
        long a=nums[nums.length-1],b=nums[nums.length-2];
        return (long)(a*b*Math.pow(10,5));
    }
}