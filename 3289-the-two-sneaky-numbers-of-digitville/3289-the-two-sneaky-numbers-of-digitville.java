class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        int n=nums.length;
        boolean seen[]=new boolean[n];
        int ans[]=new int[2];

        int i=0;
        for(int num:nums){
            if(seen[num]){
                ans[i]=num;
                i++;
            }else{
                seen[num]=true;
            }
        }

        return ans;
    }
}