class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        long N=m*n;
        long Sn=N*(N+1)/2;
        long S2n=(N*(N+1)*(2*N+1))/6;
        long S1=0;
        long S2=0;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
             S1+=grid[i][j];
             S2+=grid[i][j]*grid[i][j];
            }
        }
        long val1=S1-Sn;
        long val2=S2-S2n;
        val2=val2/val1;
        long x=(val1+val2)/2;
        long y=x-val1;
int arr[]={(int)x,(int)y};
return arr;
        
    }
}