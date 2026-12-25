class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        
        int[] res1 =new int[n/2];
        int[] res2 =new int[n/2];

        int id=0;
        int id1=0;

        for(int ele : nums){
            if(ele>=0){
                res1[id++]=ele;
            } else {
                res2[id1++]=ele;
            }
        }
        
        int idx1=0;
        int idx2=0;
        for(int i=0;i<n;i++) {

            if(i%2==0){
                ans[i]=res1[idx1++];
            } else {
                ans[i]=res2[idx2++];
            }
        }

        return ans;
    }
}