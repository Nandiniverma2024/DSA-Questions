class Solution {
    public boolean findSubarrays(int[] nums) {
        int n=nums.length;
        int left=0, right=0;
        int sum=0;
        HashSet<Integer> set=new HashSet<>();
        while(right<n){
            sum+=nums[right];
            if(right-left+1<2){
                right++;
            }else if(right-left+1==2){
                if(!set.contains(sum)){
                    set.add(sum);
                }else{
                    return true;
                }

                sum-=nums[left];
                left++;
                right++;
            }
        }
        return false;
    }
}