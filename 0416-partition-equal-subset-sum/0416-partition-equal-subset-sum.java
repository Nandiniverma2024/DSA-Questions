class Solution {
    public boolean canPartition(int[] nums) {
        int n=nums.length;
        int sum=0;
        for(int i=0; i<n; i++){
            sum+=nums[i];
        }

        if(sum%2!=0){
            return false;
        }

        // check only for one half , other will also exist
        return subSetSum(sum/2, n, nums);
    }
    public boolean subSetSum(int sum, int n, int arr[]){
        boolean dp[][]=new boolean[n+1][sum+1];
        // Step1: Initialize 1st row and col
        for(int i=0; i<=n; i++){
            for(int j=0; j<=sum; j++){
                if(i==0){
                    dp[i][j]=false;
                }
                if(j==0){
                    dp[i][j]=true;
                }
            }
        }

        // Step2: fill remaining table
        for(int i=1; i<=n; i++){
            for(int j=1; j<=sum; j++){
                if(arr[i-1]<=j){
                    dp[i][j]=dp[i-1][j-arr[i-1]] || dp[i-1][j];
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }

        return dp[n][sum];
    }
}