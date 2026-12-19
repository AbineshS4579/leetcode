class Solution {
    static int max=0;
    static void maze(int a[][],boolean[][] tr,int i,int j,int sum){
        int n=a.length;
        int m=a[0].length;
        if(i<0||j<0||i>=n||j>=m||tr[i][j]||a[i][j]==0) {
            return;
        }
        sum=sum+a[i][j];
           max=Math.max(max,sum);
        tr[i][j]=true;
        maze(a,tr,i-1,j,sum);
        maze(a,tr,i+1,j,sum);
        maze(a,tr,i,j-1,sum);
        maze(a,tr,i,j+1,sum);
        tr[i][j]=false;
    }
    public int getMaximumGold(int[][] grid) {
        max=0;
        boolean[][] tr=new boolean[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                maze(grid,tr,i,j,0);
            }
        }
        return max;
    }
}