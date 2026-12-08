class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long prefix[]=new long[n];

        long minAvg=Long.MAX_VALUE;
        int ans=-1;

        prefix[0]=nums[0];
        for(int i=1; i<n; i++){
            prefix[i]=prefix[i-1]+nums[i];
        }

        for(int i=0; i<n; i++){
            if(minAvg>avg(i, nums, prefix)){
                minAvg=avg(i, nums, prefix);
                ans=i;
            }
        }
        return ans;
    }
    public long avg(int i, int nums[], long prefix[]){
        int n=nums.length;
        long sum1=prefix[i];
        int n1=i+1;

        long avg1=sum1/n1;

        int n2=n-i-1;
        long avg2=0;
        
        if(n2!=0){
            long sum2=prefix[n-1]-prefix[i];
            avg2=sum2/n2;
        }

        return Math.abs(avg1-avg2);
    }
}