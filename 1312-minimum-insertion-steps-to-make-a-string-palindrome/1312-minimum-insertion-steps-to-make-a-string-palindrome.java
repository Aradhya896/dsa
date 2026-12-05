class Solution {
    public int minInsertions(String s) {
        int n=s.length();
        int dp[][]=new int[n][n];
        for(int i[]:dp){
            Arrays.fill(i,-1);
        }
        return func(0,n-1,s,dp);
    }
    int func(int i,int j,String s,int dp[][]){
        //if(i<=0 || j<=0){
        //  return 0;
       // }
       if(i==j){
            return 0;
        }if(i>j){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int c1=0;
        int c2=0;
        int c3=0;
        if(s.charAt(i)==s.charAt(j)){
            return dp[i][j]=func(i+1,j-1,s,dp);
        }
            c2=1+func(i+1,j,s,dp);
            c3=1+func(i,j-1,s,dp);
        return dp[i][j]=Math.min(c2,c3);
    }
}