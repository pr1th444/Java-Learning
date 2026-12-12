package day4;

import java.util.*;

class LC56 {
    public int[][] merge(int[][] intervals) {
        //Step 1: Sort the intervals

        Arrays.sort(intervals,(a,b) -> Integer.compare(a[0], b[0]));
        List<int[]> result = new ArrayList<>();

        //Step 2: Add the first interval

        result.add(intervals[0]);

        //Step 3: Compare and merge intervals

        for(int i = 1; i < intervals.length; i++){
            int[] last = result.get(result.size() - 1);
            if(intervals[i][0] <= last[1]){
                last[1] = Math.max(last[1], intervals[i][1]);
            }
            else{
                result.add(intervals[i]);
            }
        }
        return result.toArray(new int[result.size()][]);
    }
}
