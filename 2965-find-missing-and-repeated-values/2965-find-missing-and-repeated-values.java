class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int arr[]=new int[2];
        HashMap<Integer,Integer>mp=new HashMap<>();

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                mp.put(grid[i][j],mp.getOrDefault(grid[i][j],0)+1);
            }
        }
        for(int i=1;i<=m*n;i++){
            if(mp.containsKey(i) && mp.get(i)==2){
                arr[0]=i;
            }
            if(!mp.containsKey(i)){
                arr[1]=i;
            }
        }
        return arr;
    }
}