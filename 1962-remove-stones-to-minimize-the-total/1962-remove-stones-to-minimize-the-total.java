class Solution {
    public int minStoneSum(int[] piles, int k) {
       PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        int total=0;

        for(int ele:piles) {
            pq.offer(ele);
            total+=ele;
        }

        while (k > 0) {
            int curr = pq.poll();

            int removed = curr / 2;
            total -= removed;

            pq.offer(curr - removed);
            k--;
        }

        return total;
    }
}