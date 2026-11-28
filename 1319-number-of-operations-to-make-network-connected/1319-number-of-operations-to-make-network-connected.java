class DisjointSet{
    int parent[];
    int rank[];
    int size[];
    DisjointSet(int n){
        parent=new int[n];
        rank=new int[n];
        size=new int[n];
        
        for(int i=0; i<n; i++){
            parent[i]=i; //initially sab khud ke parent h
            rank[i]=0; //initially sabki rank 0 h
            size[i]=1; // intially sabka size 1 h
        }
    }
    
    public int findUparent(int x){
        if(parent[x]==x){
            return x;
        }
        return parent[x]=findUparent(parent[x]);
    }
    
    // check for cycle (if ultimate parent are same that means cycle exist)
    // and we will not add that node and edge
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
            parent[ulp_x]=ulp_y;
            size[ulp_y]++;
        }else{
            parent[ulp_y]=ulp_x;
            size[ulp_x]++;
        }
    }
    
    public void unionByRank(int u, int v){
        int ulp_x=findUparent(u);
        int ulp_y=findUparent(v);
        
        if(ulp_x==ulp_y){
            return;
        }
        
        if(rank[ulp_x]<rank[ulp_y]){
            parent[ulp_x]=ulp_y;
        }else if(rank[ulp_y]<rank[ulp_x]){
            parent[ulp_y]=ulp_x;
        }else{
            parent[ulp_y]=ulp_x;
            rank[ulp_x]++;
        }
    }
}

class Solution {
    public int makeConnected(int n, int[][] connections) {
        DisjointSet ds=new DisjointSet(n);
        int extraEdge=0;
        for(int i=0; i<connections.length; i++){
            int u=connections[i][0];
            int v=connections[i][1];

            if(ds.find(u,v)){
                extraEdge++;
            }else{
                ds.unionBySize(u,v);
            }
        }

        int CompCnt=0; //component cnt(parent cnt)
        for(int i=0; i<n; i++){
            if(ds.parent[i]==i){
                CompCnt++;
            }
        }

        if(extraEdge>=CompCnt-1){
            return CompCnt-1;
        }

        return -1;
    }
}