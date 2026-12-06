class Solution {
    public int numDistinct(String s, String t) {
       int m=s.length();
       int n=t.length();
       int dp[][]=new int[m][n];
       for(int i[]:dp){
   Arrays.fill(i,-1);
       }
       return func(m-1,n-1,s,t,dp); 
    }
    int func(int i,int j, String s,String t,int dp[][]){
        if(j<0){
            return 1;
        }if(i<0){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int c1=0;
        int c2=0;
        if(s.charAt(i)==t.charAt(j)){
            c1=func(i-1,j-1,s,t,dp)+func(i-1,j,s,t,dp);

        }else{
            c2=func(i-1,j,s,t,dp);
        }
        return dp[i][j]=c1+c2;

    }
}