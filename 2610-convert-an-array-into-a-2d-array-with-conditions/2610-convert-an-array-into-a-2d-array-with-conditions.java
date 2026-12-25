class Solution {
    public List<List<Integer>> findMatrix(int[] nums) {
        int n = nums.length;
        int[] arr = new int[n+1];

        List<List<Integer>> list = new ArrayList<>();

        for(int num:nums) {
            int freq = arr[num];
            if(freq == list.size()){
                list.add(new ArrayList<>());
            }

            list.get(freq).add(num);
            arr[num]++;

        }

        return list;
    }
}