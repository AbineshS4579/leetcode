class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> m=new HashMap<>();
        for(String f:arr){
            m.put(f,m.getOrDefault(f,0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(m.get(arr[i])==1){
                k--;
                if(k==0)return arr[i];
            }
        }
        return "";
    }
}