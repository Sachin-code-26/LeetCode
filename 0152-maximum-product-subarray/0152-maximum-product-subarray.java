class Solution {
    public int maxProduct(int[] nums) {
        int currMax=nums[0];
        int currMin=nums[0];
        int maxProd = nums[0];
        int n= nums.length;

        for(int i=1;i<n;i++) {
            int temp = currMax;

            currMax = Math.max(nums[i],
                      Math.max(nums[i]*currMax, nums[i]*currMin));

            currMin = Math.min(nums[i],
                      Math.min(nums[i]*temp, nums[i]*currMin));

            maxProd = Math.max(maxProd, currMax);
        }

        return maxProd;
    }

}