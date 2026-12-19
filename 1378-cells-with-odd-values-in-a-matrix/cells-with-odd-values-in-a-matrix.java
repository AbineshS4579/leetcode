// class Solution {
//     public int oddCells(int m, int n, int[][] indices) {
//       int a[]=new int[m],b[]=new int[n];
//       for(int g[]:indices){
//         a[g[0]]++;
//         b[g[1]]++;
//       }
//       int c=0;
//       for(int i=0;i<m;i++){
//         for(int j=0;j<n;j++){
//             if((a[i]+b[j])%2!=0){c++;}
//         }
//       }
//       return c;
//     }
// }
class Solution {
    public int oddCells(int m, int n, int[][] indices) {
      int a[][]=new int[m][n];
    for(int g[]:indices){
      for(int i=0;i<m;i++){
        for(int j=0;j<n;j++){
                if(i==g[0]){
                    a[i][j]++;
                }
                if(j==g[1]){
                    a[i][j]++;
                }
            }
        }
      }
      int c=0;
      for(int g[]:a){
        for(int d:g){
            if(d%2!=0)c++;
        }
      } 
      return c; 
    }
}