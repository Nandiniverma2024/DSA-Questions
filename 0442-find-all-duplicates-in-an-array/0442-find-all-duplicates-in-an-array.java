class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int i=0;
        int n=nums.length;
        Arrays.sort(nums);
        List<Integer> li=new ArrayList<>();
        for(int j=1; j<n; j++){
            if(nums[i]==nums[j]){
                li.add(nums[i]);
            }
            i=j;
        }
        return li;
    }
}