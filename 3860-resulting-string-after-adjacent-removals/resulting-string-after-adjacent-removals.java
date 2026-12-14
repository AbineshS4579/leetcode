class Solution {
    public String resultingString(String s) {
       // StringBuilder t=new StringBuilder(s);
       // int i=0;
        // while(i<t.length()-1){
        //     char a=t.charAt(i),b=t.charAt(i+1);
        //     if (Math.abs(a - b) == 1 || Math.abs(a - b) == 25) {
        //         t.delete(i, i + 2);
        //         i = 0;
        //     } 
        //     else {
        //         i++;
        //     }
        // }
        StringBuilder t=new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(t.length()>0){
                char l=t.charAt(t.length()-1);
                if(Math.abs(l-c)==1||Math.abs(l-c)==25){
                    t.deleteCharAt(t.length()-1);
                    continue;
                }
            }
             t.append(c);
        }
        return t.toString();
    }
}