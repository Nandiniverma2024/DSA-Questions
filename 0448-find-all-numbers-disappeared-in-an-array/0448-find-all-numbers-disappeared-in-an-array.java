class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        int n=nums.length;
        for(int i=0; i<n; i++){
            set.add(nums[i]);
        }
        List<Integer> li=new ArrayList<>();
        for(int i=1; i<=n; i++){
            if(!set.contains(i)){
                li.add(i);
            }
        }
        return li;
    }
}