class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {
        Map<Integer, Integer> lost = new HashMap<>();

        for(int[] arr: matches) {
            int lose = arr[1];
            lost.put(lose,lost.getOrDefault(lose,0)+1);
        }

        List<Integer> ZeroLoss= new ArrayList<>();
        List<Integer> OneLoss= new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        for(int[] arr:matches) {
            int win=arr[0];
            int lose = arr[1];

            if(!lost.containsKey(win)) {
                ZeroLoss.add(win);
                lost.put(win,2);
            }

            if (lost.get(lose) == 1) {
                OneLoss.add(lose);
            }
        }

        Collections.sort(ZeroLoss);
        Collections.sort(OneLoss);

        result.add(ZeroLoss);
        result.add(OneLoss);

        return result;
    }
}