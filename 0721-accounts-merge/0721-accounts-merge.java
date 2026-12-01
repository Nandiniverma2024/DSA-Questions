class DisjointSet{
    int parent[];
    int size[];
    DisjointSet(int n){
        parent=new int[n];
        size=new int[n];

        for(int i=0; i<n; i++){
            parent[i]=i;
            size[i]=1;
        }
    }
    // find ultimate parent
    public int findUparent(int x){
        if(parent[x]==x){
            return x;
        }
        return parent[x]=findUparent(parent[x]);
    }
    // check if cycle exist
    public boolean find(int u, int v){
        return findUparent(u)==findUparent(v);
    }
    public void unionBySize(int u, int v){
        int ulp_x=findUparent(u);
        int ulp_y=findUparent(v);
        if(ulp_x==ulp_y){
            return;
        }
        if(size[ulp_x]<size[ulp_y]){
            size[ulp_y]+=size[ulp_x];
            parent[ulp_x]=ulp_y;
        }else{
            size[ulp_x]+=size[ulp_y];
            parent[ulp_y]=ulp_x;
        }
    }
}

class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n=accounts.size();

        DisjointSet ds=new DisjointSet(n);
        HashMap<String, Integer> map=new HashMap<>();

        // Step1: mapping all email with index
        for(int i=0; i<n; i++){
            for(int j=1; j<accounts.get(i).size(); j++){
                String email=accounts.get(i).get(j);
                if(!map.containsKey(email)){
                    map.put(email, i);
                }else{
                    ds.unionBySize(i, map.get(email)); //(3,0)
                }
            }
        }

        // Step2: Merge similar email into one list
        ArrayList<String> merged[]=new ArrayList[n]; //array of ArrayList
        for(int i=0; i<n; i++){
            merged[i]=new ArrayList<>(); //assign AL to each index
        }
        for(Map.Entry<String, Integer> it:map.entrySet()){
            String email=it.getKey();
            int node=ds.findUparent(it.getValue()); // find u Parent , 3 ke lia 0 U parent h
            merged[node].add(email); //all common nodes at same idx
        }

        // Step3: sort all email 
        List<List<String>> ans=new ArrayList<>();
        for(int i=0; i<n; i++){
            if(merged[i].size()==0){ //if no list on idx
                continue;
            }
            Collections.sort(merged[i]);
            ArrayList<String> temp=new ArrayList<>();
            temp.add(accounts.get(i).get(0));
            temp.addAll(merged[i]);

            ans.add(temp);
        }
        return ans;
    }
}