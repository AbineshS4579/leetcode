class Solution {
    public int minDeletion(String s, int k) {
        Map<Character,Integer> m=new HashMap<>();
        for(char c:s.toCharArray()){
            m.put(c,m.getOrDefault(c,0)+1);
        }
        int d=0;
        while(m.size()>k){
           char key=' ';
           int min=Integer.MAX_VALUE;
           for(char i:m.keySet()){
            if(min>m.get(i)){
                min=m.get(i);
                key=i;
            }
           }
           d+=m.get(key);
           m.remove(key);
        }
        return d;
    }
}