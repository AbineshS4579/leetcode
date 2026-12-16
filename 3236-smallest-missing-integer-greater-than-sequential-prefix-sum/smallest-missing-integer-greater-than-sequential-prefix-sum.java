class Solution {
    public int missingInteger(int[] nums) {
        int sum=nums[0];
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]+1==nums[i+1])sum+=nums[i+1];
            else break;
        }
        Set<Integer> s=new HashSet<>();
        for(int x:nums)s.add(x);
        while(s.contains(sum))sum++;
        return sum;
    }
}