class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int i=0;
        int j=0;
        int n = nums.length;

        int[] prefix_sum = new int[n];
        prefix_sum[0]=nums[0];

        for(int k=1;k<n;k++) {
            prefix_sum[k]+=nums[k]+prefix_sum[k-1];
        }

        int min_size=Integer.MAX_VALUE;

        while(i<n && j<n) {
            int sum = prefix_sum[j]-(i>0?prefix_sum[i-1]:0);
            if(sum>=target) {
                min_size=Math.min(min_size,j-i+1);
                i++;
            }
            if(sum<target){
                j++;
            }
        }

        return min_size<Integer.MAX_VALUE?min_size:0;
    }
}