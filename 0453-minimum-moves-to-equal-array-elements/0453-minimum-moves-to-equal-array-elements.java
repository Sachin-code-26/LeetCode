class Solution {
    public int minMoves(int[] nums) {
        int min= nums[0];
        for(int ele : nums) {
            min=Math.min(ele,min);
        }

        int moves=0;

        for(int ele : nums) {
            moves+=ele-min;
        }

        return moves;
    }
}