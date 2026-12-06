class Solution {
    public int minDistance(String word1, String word2) {
        int n1=word1.length();
        int n2=word2.length();
        int dp[][]=new int[n1][n2];
        for(int i[]:dp){
            Arrays.fill(i,-1);
        }
        return func(n1-1,n2-1,word1,word2,dp);
    }int func(int i,int j,String word1,String word2,int dp[][]){
        if(i<0){
            return j+1;

        }if(j<0){
            return i+1;

        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int c1=0;
        int c2=0;int c3=0;
if(word1.charAt(i)==word2.charAt(j)){
    return dp[i][j]=func(i-1,j-1,word1,word2,dp);
}
c2=1+func(i,j-1,word1,word2,dp);
c3=1+func(i-1,j,word1,word2,dp);
return dp[i][j]=Math.min(c2,c3);
//return c1;
    }
}