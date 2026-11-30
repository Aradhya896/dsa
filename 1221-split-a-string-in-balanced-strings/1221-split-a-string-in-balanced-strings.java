class Solution {
    public int balancedStringSplit(String s) {
        int n=s.length();
        int l=0;
        int r=0;
        int c=0;
        if(n%2!=0){
            return 0;
            
        }
        for(int i=0;i<n;i++){
         if(s.charAt(i)=='R'){
            r++;
         }
         else{
            r--;
         }
         if(r==0){
            c++;
         }
        }
        return c;

    }
}