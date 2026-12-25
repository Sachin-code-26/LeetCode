class Solution {
    public int minDeletions(String s) {
        int[] freq = new int[26];
        int n=s.length();
        int result=0;

        Set<Integer> set = new HashSet<>();

        for(int i=0;i<n;i++) {
            char ch = s.charAt(i);
            freq[ch-'a']++;
        }

        for(int i=0;i<26;i++) {

            while(freq[i]>0 && set.contains(freq[i])) {
                freq[i]--;
                result++;
            }

            set.add(freq[i]);
        }

        return result;
    }
}