class Solution {

      int[] sum;
      Random random = new Random();

    public Solution(int[] w) {

      sum = new int[w.length];
      sum[0] = w[0];

      for(int i =1; i<w.length;i++) {
        sum[i] = sum[i-1] + w[i];
      }
        
    }
    
    public int pickIndex() {
        int target = random.nextInt(sum[sum.length-1]) + 1;

        int low = 0;
        int high = sum.length-1;

        while(low<high) {
            int mid = low + (high-low) /2;

            if(sum[mid]<target) {
                low=mid+1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */