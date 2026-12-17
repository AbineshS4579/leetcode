class Solution {
    public int[] findEvenNumbers(int[] digits) {
        Set<Integer> l=new TreeSet<>();
        int n=digits.length;
        for(int i=0;i<n;i++){
            if(digits[i]==0)continue;
            for(int j=0;j<n;j++){
                if(i==j)continue;
                for(int k=0;k<n;k++){
                    if(i==k||j==k)continue;
                    int temp=digits[i]*100+digits[j]*10+digits[k];
                    if(temp%2==0){
                        l.add(temp);
                    }
                }
            }
        }
        int a[]=new int[l.size()];
        int v=0;
        for(int i:l){
            a[v++]=i;
        }
        return a;
    }
}