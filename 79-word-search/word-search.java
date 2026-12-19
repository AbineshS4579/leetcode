class Solution {
   // static boolean tr=false;
    public boolean check(char[][] c,int s,String p,int i,int j){
        if(s==p.length()){
            return true;
        }
        if(i<0||j<0||i>=c.length||j>=c[0].length){
            return false;
        }
        if(c[i][j]!=p.charAt(s))return false;
        boolean ans=false;
        char ch=c[i][j];
        c[i][j]='$';
        if(check(c,s+1,p,i+1,j)||
        check(c,s+1,p,i-1,j)||
        check(c,s+1,p,i,j+1)||
        check(c,s+1,p,i,j-1))ans=true;
        c[i][j]=ch;
        return ans;
    }
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(check(board,0,word,i,j))return true;
            }
        }
       return  false;
        
    }
}