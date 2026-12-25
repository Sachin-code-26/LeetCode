class Solution {
    public int minCost(String colors, int[] neededTime) {
        int n = colors.length();
        int time=0;
        int PrevMax=0;

        
        for(int i=0;i<n;i++){
            int curr = neededTime[i];

            if(i>0 && colors.charAt(i)!=colors.charAt(i-1)){
                PrevMax=curr;
            } else {
                time+= Math.min(PrevMax,curr);
                PrevMax = Math.max(PrevMax,curr);
            }
        }

        return time;
    }
}