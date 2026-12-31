class Solution {
    public int findCenter(int[][] edges) {
        int maxNode = 0;

        // Find the largest node number
        for (int[] edge : edges) {
            maxNode = Math.max(maxNode, Math.max(edge[0], edge[1]));
        }

        int[] indegree = new int[maxNode + 1];

        for(int[] edge:edges) {
          int x=edge[0];
          int y=edge[1];
          indegree[x]++;
          indegree[y]++;
        }

        for(int i=1;i<=maxNode;i++) {
            if(indegree[i]==maxNode-1) {
                return i;
            }
        }
        return -1;
    }
}