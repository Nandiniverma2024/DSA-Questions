class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1){
            return nums[0];
        }
        if(n==2){
            return Math.max(nums[0], nums[1]);
        }
        List<Integer> li1=new ArrayList<>();
        List<Integer> li2=new ArrayList<>();

        for(int i=0; i<n-1; i++){
            li1.add(nums[i]);
        }
        for(int i=1; i<n; i++){
            li2.add(nums[i]);
        }

        return Math.max(solve(li1), solve(li2));
    }
    public int solve(List<Integer> li){
        int n=li.size();
        int dp[]=new int[n];

        dp[0]=li.get(0); //ek gahr h, to usme se chori hogi hi hogi
        if(n>=2){
            dp[1]=Math.max(li.get(0), li.get(1));
        }

        for(int i=2; i<n; i++){
            dp[i]=Math.max(dp[i-1], dp[i-2]+li.get(i));
        }

        return dp[n-1];
    }
}