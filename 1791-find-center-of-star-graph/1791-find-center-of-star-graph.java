class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int k=0;
        int m=edges[0].length;
        int ans[]=new int[n*m];
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
            ans[k++] =edges[i][j];
            }
        }
        int d=ans.length;
        int store=0;
        for(int i=0; i<2; i++){
        for(int j=2; j<4; j++){
            if(ans[i]==ans[j]){
                store=ans[i];
            }

        }
        }
        return store;
    }
}