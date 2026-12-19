class Solution {
     List<List<Integer>> l=new ArrayList<>();
    public void com(List<Integer> li,int n,int k,int st){
        if(li.size()==k){
            l.add(new ArrayList<>(li));
            return;
        }
        for(int i=st;i<=n;i++){
            if(li.contains(i))continue;
            li.add(i);
            com(li,n,k,i+1);
            li.remove(li.size()-1);
        }

    }
    public List<List<Integer>> combine(int n, int k) {
        com(new ArrayList<>(),n,k,1);
        return l;
    }
}