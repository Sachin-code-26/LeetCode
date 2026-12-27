class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int time =0;

        int n = garbage.length;
        int M=0;
        int P=0;
        int G=0;

        for(int i=0;i<n;i++) {

            for(int j=0;j<garbage[i].length();j++) {

                if(garbage[i].charAt(j)=='M') {
                        M=i;
                }

                else if (garbage[i].charAt(j)=='P') {
                        P=i;
                }

                else if(garbage[i].charAt(j)=='G') {
                        G=i;
                }

                time++;
            }
        }

        for(int i=1;i<travel.length;i++) {
            travel[i]+=travel[i-1];
        }

        time += M > 0 ? travel[M - 1] : 0;
        time += P > 0 ? travel[P - 1] : 0;
        time += G > 0 ? travel[G - 1] : 0;

        return time;

    }
}