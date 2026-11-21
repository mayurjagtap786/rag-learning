import org.w3c.dom.ls.LSOutput;

import java.util.ArrayList;
import java.util.List;

public class Example1 {

//    Example 1:
//    Input: intervals = [[1,3],[6,9]], newInterval = [2,5]
//    Output: [[1,5],[6,9]]

//    Example 2:
//    Input: intervals = [[1,2],[3,5],[6,7],[8,10],[12,16]], newInterval = [4,8]
//    Output: [[1,2],[3,10],[12,16]]
//    Explanation: Because the new interval [4,8] overlaps with [3,5],[6,7],[8,10].

//    Constraints:
//
//            0 <= intervals.length <= 104
//    intervals[i].length == 2
//            0 <= starti <= endi <= 105

//    Example 3 :
//
//            [3,5,7,8,10,12] new [1,6] then out [1,6,7,8,10,12]

public static int [] [] insert(int[] [] intervals, int[] newInterval){

    List<int[]> result = new ArrayList<>();
    int i=0 ,n = intervals.length ;
    // Adds intervals before new intervals
    while(i< n  && intervals[i][1] < newInterval[0]){
        result.add(intervals[i]);
        i++;
    }


    return intervals;
}
    public static void main(String[] args) {

    int [][] intervals = {
            {1,3},
            {6,8}
    };
    int [] newIntervals = {2,5};

        insert(intervals,newIntervals);


    }


}
