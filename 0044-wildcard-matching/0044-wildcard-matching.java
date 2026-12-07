class Solution {
    public boolean isMatch(String s, String p) {
        int m=s.length();
        int n=p.length();
        Boolean dp[][]=new Boolean[m][n];
       
        return func(m-1,n-1,s,p,dp);
    }
    boolean func(int i,int j,String s,String p,Boolean dp[][]){
        if(i<0 && j<0){
           return true;
        }
        if(j<0 && i>=0){
            return false;
        }
        if(i<0 && j >=0){
            for(int k=0;k<=j;k++){
                if(p.charAt(k)!='*'){
                    return false;
                }}
                return true;
           } if(dp[i][j]!=null){
                return dp[i][j];
            
        }
        if(s.charAt(i)==p.charAt(j) || p.charAt(j)=='?'){
            return dp[i][j]=func(i-1,j-1,s,p,dp);

        }if(p.charAt(j)=='*'){
            return dp[i][j]=(func(i-1,j,s,p,dp) || func(i,j-1,s,p,dp));
        }
        return dp[i][j]=false;
    }
}