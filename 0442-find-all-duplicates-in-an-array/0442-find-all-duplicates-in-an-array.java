class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> li=new ArrayList<>();
        int n=nums.length;
        for(int i=0; i<n; i++){
            int val=Math.abs(nums[i]);
            int idx=val-1; //since we have val from 1 to n
            if(nums[idx]<0){
                li.add(val);
            }else{
                nums[idx]=-nums[idx];
            }
        }
        return li;
    }
}