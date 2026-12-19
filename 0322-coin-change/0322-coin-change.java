class Solution {
    public int coinChange(int[] coins, int amount) {
        int n=coins.length;
        int dp[][]=new int[n+1][amount+1];

        // initialization
        for(int i=0; i<=n; i++){
            dp[i][0]=0; //0 coin choose krnge
        }
        // For row 0
        for(int j=0; j<=amount; j++){
            dp[0][j]=Integer.MAX_VALUE-1;
        }
        // For row 1
        for(int j=0; j<=amount; j++){
            // count[0] => i.e n=1, row 0
            if(j%coins[0] == 0){
                dp[1][j]=j/coins[0];
            }else{
                dp[1][j]=Integer.MAX_VALUE-1;
            }
        }

        for(int i=2; i<=n; i++){
            for(int j=1; j<=amount; j++){
                if(coins[i-1]<=j){
                    dp[i][j]=Math.min(1+dp[i][j-coins[i-1]], dp[i-1][j]);
                }else{
                    dp[i][j]=dp[i-1][j];
                }
            }
        }

        if(dp[n][amount]==Integer.MAX_VALUE-1){
            return -1;
        }

        return dp[n][amount];
    }
}