class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;
        int sum=0;
        for(int i:nums){
            sum+=i;
        }
        if(sum-target<0 || (sum-target)%2!=0) return 0;
        int x=(sum-target)/2;
        int dp[][]=new int[n][x+1];
        for(int i[]:dp){
        Arrays.fill(i,-1);
         } return func(n-1,x,nums,dp);

    }
    int func(int i,int x , int nums[],int dp[][]){
        if(i==0){
         if(x==0 && nums[i]==0) return 2;
         if(x==0 || nums[i]==x) return 1;
        return 0;
    }if(dp[i][x]!=-1){
        return dp[i][x];
    }
    int take=0;
    if(nums[i]<=x){
        take=func(i-1,x-nums[i],nums,dp);
    }
   int nottake=func(i-1,x,nums,dp);
     return dp[i][x]=take+nottake;
    }
   

}