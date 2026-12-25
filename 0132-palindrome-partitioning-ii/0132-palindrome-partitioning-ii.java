class Solution {
    static int dp[][];
    public int minCut(String s) {
        int n=s.length();

        dp=new int[n][n];

        for(int i=0; i<n; i++){
            Arrays.fill(dp[i], -1);
        }

        return solve(s, 0, n-1);
    }
    public static int solve(String s, int i, int j){
        if(i>=j || isPalindrome(s, i, j)){
            return 0;
        }

        if(dp[i][j]!=-1){
            return dp[i][j];
        }

        int min=Integer.MAX_VALUE;
        for(int k=i; k<j; k++){

            if(isPalindrome(s, i, k)){ //agr left part palindrome h
                int right;
                // Right subpart
                if(dp[k+1][j]!=-1){
                    right=dp[k+1][j];
                }else{
                    right=solve(s, k+1, j);
                    dp[k+1][j]=right; //jo bi left se val cal hoke aai h
                }

                int temp=1+right;
                min=Math.min(min, temp);

            }
              
        }
        dp[i][j]=min;
        return dp[i][j];
    }

    public static boolean isPalindrome(String s, int i, int j){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}