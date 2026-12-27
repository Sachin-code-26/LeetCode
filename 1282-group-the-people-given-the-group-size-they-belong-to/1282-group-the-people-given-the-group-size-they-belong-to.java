class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        int n = groupSizes.length;
        
        List<List<Integer>> result = new ArrayList<>();
        Map<Integer,List<Integer>> map = new HashMap<>();

        for(int i=0;i<n;i++){
            int size = groupSizes[i];

            if(!map.containsKey(size)) {
                map.put(size,new ArrayList<>());
            }

            List<Integer> list = map.get(size);
            list.add(i);


            if(list.size()==size) {
                result.add(list);
                map.put(size,new ArrayList<>());
            }
        }


        return result;
    }
}