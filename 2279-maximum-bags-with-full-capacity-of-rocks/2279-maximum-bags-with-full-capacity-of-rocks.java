class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        int n=capacity.length;
        int[] required = new int[n];
        int full=0;

        for(int i=0;i<n;i++) {
            required[i]=capacity[i]-rocks[i];
        }

        Arrays.sort(required);

        for(int i=0;i<n;i++) {
            if(required[i]>additionalRocks){
                break;
            }
            additionalRocks-=required[i];
            full++;
        }

        return full;
    }
}