class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int k=0;
        int merger[]=new int[m+n];
    int i=0;
    int j=0;
            while(i<m && j<n){
                if(nums1[i]<=nums2[j])
                    merger[k++]=nums1[i++];                
            else
                merger[k++]=nums2[j++];
            
        }
       
        while(i<m){
            merger[k++]=nums1[i];
            i++;
        }
        while(j<n){
            merger[k++]=nums2[j];
            j++;
        }
        for(int x=0; x<merger.length; x++){
            nums1[x]=merger[x];
        }

    }

}