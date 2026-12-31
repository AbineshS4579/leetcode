class Solution {
    public int longestConsecutive(int[] nums) {
        // List<Integer> s=new ArrayList<>();
        // for(int i:nums){
        //     s.add(i);
        // }
        // Collections.sort(s);
        // s=new ArrayList<>(new LinkedHashSet<>(s));
        // int k=s.get(0);
        // int count=0,max=0;
        // for(int i=0;i<s.size();i++){
        //     if(k==s.get(i)){
        //         k+=1;
        //         count++;
        //         max=Math.max(max,count);
        //     }
        //     else {
        //         k=s.get(i);
        //         count=1;
        //     }
        // }
        Set<Integer> s=new HashSet<>();
     
        for(int i:nums)s.add(i);
        int k=0;
        int max=0,count=0;
        for(int i:s){
            if(!s.contains(i-1)){
                count=1;
                int n=i;
                while(s.contains(++n)){
                    count++;
                }
                max=Math.max(max,count);
            }
        }
        return max;
    }
}