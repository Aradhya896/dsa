class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length-1;
       int dp[][]=new int[n+1][amount+1];
       for(int rows[]:dp){
        Arrays.fill(rows,-1);
       }
        int ans= func(coins.length-1,amount,coins,dp);
        if(ans!=(int)1e9){
            return ans;
        }
            return -1;
        
    }
    int func(int i, int amt,int coins[],int dp[][]){
        if(amt==0){
            return 0;
        }
        
        if(amt<0 || i<0){
           return (int)1e9; 
        }
        if(dp[i][amt]!=-1){
            return dp[i][amt];
        }
        int c1=0;
        int c2=0;
       
            c1=1+func(i,amt-coins[i],coins,dp);
        
        c2=func(i-1,amt,coins,dp);

        return dp[i][amt]=Math.min(c1,c2);
       
    }
}