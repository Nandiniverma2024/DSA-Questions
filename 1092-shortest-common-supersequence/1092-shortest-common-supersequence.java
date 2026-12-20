class Solution {
    public String shortestCommonSupersequence(String str1, String str2) {
        int n=str1.length();
        int m=str2.length();
        int dp[][]=new int[n+1][m+1];

        // Step1: Find lcs and fill table
        // initialization
        for(int i=0; i<=n; i++){
            dp[i][0]=0;
        }
        for(int j=0; j<=m; j++){
            dp[0][j]=0;
        }

        for(int i=1; i<=n; i++){
            for(int j=1; j<=m; j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    dp[i][j]=1+dp[i-1][j-1];
                }else{
                    dp[i][j]=Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }

        // Step2: print shortest common supersequence
        int i=n, j=m; //representing last cell
        StringBuilder sb=new StringBuilder();

        // build suoersequence from last
        while(i>0 && j>0){
            if(str1.charAt(i-1)==str2.charAt(j-1)){
                sb.append(str1.charAt(i-1));
                i--;
                j--;
            }else{
                if(dp[i-1][j]>dp[i][j-1]){
                    sb.append(str1.charAt(i-1));
                    i--;
                }else if(dp[i][j-1]>=dp[i-1][j]){
                    sb.append(str2.charAt(j-1));
                    j--;
                }
            }
        }


        // koi ek case hi chalega
        while(i>0){  // leftover(i.e j==0)
            sb.append(str1.charAt(i-1));
            i--;
        }
        while(j>0){
            sb.append(str2.charAt(j-1));
            j--;
        }

        return sb.reverse().toString();
    }
}