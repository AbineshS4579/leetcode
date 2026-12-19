class Solution {
   // static boolean tr=false;
    public boolean check(char[][] c,String s,String p,int i,int j){
        if(s.equals(p)){
            return true;
        }
        if(i<0||j<0||i>=c.length||j>=c[0].length){
            return false;
        }
        if(c[i][j]!=p.charAt(s.length()))return false;
        boolean ans=false;
        char ch=c[i][j];
        c[i][j]='$';
        if(check(c,s+ch,p,i+1,j)||
        check(c,s+ch,p,i-1,j)||
        check(c,s+ch,p,i,j+1)||
        check(c,s+ch,p,i,j-1))ans=true;
        c[i][j]=ch;
        return ans;
    }
    public boolean exist(char[][] board, String word) {
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(check(board,"",word,i,j))return true;
            }
        }
       return  false;
        
    }
}