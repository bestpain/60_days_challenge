import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    public static void main(String[] args) {
        int[][] input = {{1,3}, {2,6}, {8,10}, {9,12}};

        findMergeIntervals(input).forEach(result -> System.out.println(Arrays.deepToString(result)));
    }

    public static List<int[][]> findMergeIntervals(int[][] input){

        if (input == null || input.length == 0) {
            return new ArrayList<>();
        }

        Arrays.sort(input, (a,b) -> a[0] - b[0]);
        List<int[][]> result = new ArrayList<>();
        result.add(new int[][]{{input[0][0], input[0][1]}});
        int topIndex = 0;

        for(int i=1;i<input.length;i++){
            int[][] top = result.get(topIndex);
            if(top[0][1] >= input[i][0]){
                if(top[0][1] <= input[i][1]){
                    top[0][1] = input[i][1];
                    result.set(topIndex , new int[][]{{top[0][0], input[i][1]}});
                }
            }else{
                result.add(new int[][]{{input[i][0], input[i][1]}});
                topIndex++;
            }
        }
        return result;
    }
}
