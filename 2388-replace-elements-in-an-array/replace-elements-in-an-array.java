class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // List<Integer> l=new ArrayList<>();
        // for(int n:nums){
        //     l.add(n);
        // }
        // for(int i=0;i<operations.length;i++){
        //     int a=operations[i][0],b=operations[i][1];
        //     if(l.contains(a)){
        //         l.set(l.indexOf(a),b);
        //     }
        // }
        // for(int i=0;i<nums.length;i++){
        //     nums[i]=l.get(i);
        // }
        Map<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],i);
        }
        for(int[] o:operations){
            int old=o[0],newn=o[1],index=m.get(old);
            m.remove(old);
            nums[index]=newn;
            m.put(newn,index);
        }
        return nums;
    }
}