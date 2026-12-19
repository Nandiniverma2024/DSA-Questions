class Solution {
    int dp[][]; //memoization approach
    public int longestCommonSubsequence(String text1, String text2) {
        dp=new int[1000+1][1000+1];

        for(int i=0; i<=1000; i++){
            Arrays.fill(dp[i], -1);
        }
        return solve(text1, text2, text1.length(), text2.length());
    }
    public int solve(String s1, String s2, int n, int m){
        if(n==0 || m==0){
            return 0;
        }
        if(dp[n][m]!=-1){
            return dp[n][m];
        }
        if(s1.charAt(n-1)==s2.charAt(m-1)){
            return dp[n][m]=1+solve(s1, s2, n-1, m-1);
        }

        return dp[n][m]=Math.max(solve(s1, s2, n-1, m), solve(s1, s2, n, m-1));
    }
}