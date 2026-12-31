class Solution {
    public int findCenter(int[][] edges) {
    //    Map<Integer,Integer> m=new HashMap<>();
    //    for(int i=0;i<edges.length;i++){
    //     for(int j=0;j<edges[0].length;j++){
    //         m.put(edges[i][j],m.getOrDefault(edges[i][j],0)+1);
    //     }
    //    } 
    //    int max=0,val=0;
    //    for(Map.Entry<Integer,Integer> k:m.entrySet()){
    //     if(k.getValue()>max){
    //         max=k.getValue();
    //         val=k.getKey();
    //     }
    //    }
    //    return val;
    if(edges[0][0]==edges[1][0]||edges[0][0]==edges[1][1])return edges[0][0];
    return edges[0][1];
    }
}