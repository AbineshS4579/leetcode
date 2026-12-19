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
    }
}