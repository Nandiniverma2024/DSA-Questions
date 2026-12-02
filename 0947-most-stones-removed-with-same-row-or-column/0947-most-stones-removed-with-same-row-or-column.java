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
    public int findUparent(int x){
        if(parent[x]==x){
            return x;
        }
        return parent[x]=findUparent(parent[x]);
    }
    public boolean find(int u, int v){
        return findUparent(u)==findUparent(v);
    }
    public void unionBysize(int u, int v){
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
    public int removeStones(int[][] stones) {
        int n=stones.length;
        int cnt=0; //cnt num of connected components

        DisjointSet ds=new DisjointSet(n);

        // Step1: create connected components(conenct stones)
        // connect stones of same row and col
        for(int i=0; i<n; i++){ //start from node 0
            for(int j=i+1; j<n; j++){ //start from node 0
                if((stones[i][0] == stones[j][0]) || (stones[i][1]==stones[j][1])){
                    ds.unionBysize(i, j);
                }
            }
        }

        // Step2: find connected components by using parent array
        // agr koi el khud ka paretn h i.e it is a separete component
        for(int i=0; i<n; i++){
            if(ds.parent[i]==i){
                cnt++;
            }
        }

        return n-cnt;
    }
}