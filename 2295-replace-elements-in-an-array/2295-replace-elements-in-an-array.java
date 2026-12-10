class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<n; i++){
            map.put(nums[i], i);
        }

        int m=operations.length;
        for(int i=0; i<m; i++){
            int u=operations[i][0];
            int v=operations[i][1];
            if(map.containsKey(u)){
                int idx=map.get(u);
                nums[idx]=v;

                map.remove(u);
                map.put(v, idx);
            }
        }
        return nums;
    }
}