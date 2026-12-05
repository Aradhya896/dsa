class Solution {
    public int minDistance(String word1, String word2) {
        int m=word1.length();
        int n=word2.length();
        int dp[][]=new int[m][n];
        for(int i[]:dp){
        Arrays.fill(i,-1);
         } return func(m-1,n-1,word1,word2,dp);
    }
    int func(int i,int j,String word1,String word2,int dp[][]){
        if(i<0 ){
            return j+1;
        }
        if(j<0){
            return i+1;
        }

        int c1=0;
        int c2=0;
        int c3=0;
        int c4=0;
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(word1.charAt(i)==word2.charAt(j)){
            c1=func(i-1,j-1,word1,word2,dp);
        }else{
            c2=1+func(i,j-1,word1,word2,dp);
            c3=1+func(i-1,j,word1,word2,dp);
             c4=1+func(i-1,j-1,word1,word2,dp);
            c1=Math.min(c4,Math.min(c2,c3));
        }
return dp[i][j]=c1;

    }
}