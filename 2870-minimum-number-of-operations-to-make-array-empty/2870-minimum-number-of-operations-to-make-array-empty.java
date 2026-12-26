class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;

        Map<Integer,Integer> map = new HashMap<>();
        int result=0;

        for(int ele : nums) {
            map.put(ele,map.getOrDefault(ele,0)+1);
        }

        for(Map.Entry<Integer,Integer> entry: map.entrySet()){

            int freq=entry.getValue();
            if(freq==1){
                return -1;
            }

            result+=Math.ceil((double)freq/3);
        }

        return result;
    }
}