class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int n=nums.length;

        int sum=0;
        for(int i=0; i<n; i++){
            sum+=nums[i];
        }

        int s1=(target+sum)/2; //formula => cnt subset with given sum

        if((sum+target)<0 || (sum+target)%2!=0){
            return 0;
        }

        int dp[][]=new int[n+1][s1+1];

        // initialization
        for(int i=0; i<=n; i++){
            dp[i][0]=1; //0th col
        }

        for(int j=1; j<=s1; j++){
            dp[0][j]=0; //1st col
        }

        for(int i=1; i<=n; i++){
            for(int j=0; j<=s1; j++){
                if(nums[i-1]<=j){
                    dp[i][j]=dp[i-1][j-nums[i-1]] + dp[i-1][j];
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }

        return dp[n][s1];
    }
}