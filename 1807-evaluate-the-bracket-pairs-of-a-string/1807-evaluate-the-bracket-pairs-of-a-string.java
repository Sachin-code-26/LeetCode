class Solution {
    public String evaluate(String s, List<List<String>> knowledge) {
        int n = s.length();
        int i=0;
        HashMap<String,String> map = new HashMap<>();
        for(List<String> list : knowledge) {
            map.put(list.get(0),list.get(1));
        }

        StringBuilder result = new StringBuilder();

        while(i<n) {
            char ch =s.charAt(i);

            if(Character.isAlphabetic(ch)){
                result.append(ch);
            } else {
                StringBuilder temp = new StringBuilder();
                i++;
                while(i<n && s.charAt(i)!=')'){
                    temp.append(s.charAt(i));
                    i++;
                }

                result.append(map.getOrDefault(temp.toString(), "?"));
            }
            i++;
        }

        return result.toString();
        
    }
}