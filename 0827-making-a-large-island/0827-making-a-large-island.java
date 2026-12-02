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
    public int largestIsland(int[][] grid) {
        int n=grid.length;
        DisjointSet ds=new DisjointSet(n*n);

        int dr[]={-1, 1, 0, 0};
        int dc[]={0, 0, -1, 1};

        // Step1: create connected components(connect all adjacent land)
        for(int row=0; row<n; row++){
            for(int col=0; col<n; col++){
                if(grid[row][col]==0){ // skip water cell 
                    continue;
                }

                for(int i=0; i<4; i++){
                    int nr=row+dr[i];
                    int nc=col+dc[i];

                    if(nr>=0 && nr<n && nc>=0 && nc<n && grid[nr][nc]==1){
                        int nodeNo=row*n+col;
                        int adjnodeNo=nr*n+nc;

                        ds.unionBySize(nodeNo, adjnodeNo);
                    }
                }
            }
        }

        // Step2: convert each 0 into 1, and check for max one's
        int max=0; // hr br diff 0 ko chenge krne pr kitne max 1 aaye
        for(int row=0; row<n; row++){
            for(int col=0; col<n; col++){
                if(grid[row][col]==1){ //skip land cell
                    continue;
                }
                HashSet<Integer> set=new HashSet();
                for(int i=0; i<4; i++){
                    int nr=row+dr[i];
                    int nc=col+dc[i];

                    if(nr>=0 && nr<n && nc>=0 && nc<n && grid[nr][nc]==1){
                        int adjnodeNo=nr*n+nc;

                        set.add(ds.findUparent(adjnodeNo));
                    }
                }
                int totalSize=1;
                for(int it:set){
                    totalSize+=ds.size[it];
                }
                max=Math.max(max, totalSize);
            }
        }

        // Step3: check if all el in matrix are 1
        boolean hasZero=false;
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j]==0){
                    hasZero=true;
                }
            }
        }
        if(!hasZero){ //agr 0 ni mila
            return n*n;
        }

        return max;
    }
}