class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int n=arr1.length; 
        int m=arr2.length;
        int ans[]=new int[n];
        int k=0;
        Arrays.sort(arr1);
        for(int j=0; j<m; j++){
            for(int i=0; i<n;  i++){
                if(arr1[i]==arr2[j]){
                    ans[k++]=arr1[i];
                    arr1[i]=-1;
                }
              }
           }
          for(int x : arr1){
            if(x!=-1){
            ans[k++]=x;
            } 
          }
           return ans;
    }
}