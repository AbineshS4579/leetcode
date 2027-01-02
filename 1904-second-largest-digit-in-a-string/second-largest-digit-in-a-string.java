class Solution {
    public int secondHighest(String s) {
        List<Integer> t=new ArrayList<>();
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                t.add(c-'0');
            }
        }
        t=new ArrayList<>(new LinkedHashSet<>(t));
        Collections.sort(t);
        return t.size()>1?t.get(t.size()-2):-1;
        // int fi=-1,se=-1;
        // for(int i=0;i<s.length();i++){
        //     char c=s.charAt(i);
        //     if(c>='0'&&c<='9'){
        //         if(c-'0'>fi){
        //             se=fi;
        //             fi=c-'0';
        //         }
        //         else if(c-'0'>se&&c-'0'!=fi){
        //             se=c-'0';
        //         }
        //     }
        // }
        //     return se;
        }
}
    
