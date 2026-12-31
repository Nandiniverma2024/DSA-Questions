class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, Integer> map=new HashMap<>();
        int n=edges.length;
        for(int i=0; i<n; i++){
            int u=edges[i][0];
            int v=edges[i][1];

            map.put(u, map.getOrDefault(u,0)+1);
            map.put(v, map.getOrDefault(v,0)+1);
        } 

        int maxFreq=Integer.MIN_VALUE;
        int ans=0;
        for(int key:map.keySet()){
            int freq=map.get(key);
            if(freq>maxFreq){
                maxFreq=freq;
                ans=key;
            }
        }
        return ans;
    }
}