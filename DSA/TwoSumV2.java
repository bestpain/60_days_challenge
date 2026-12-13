import java.util.*;

public class TwoSumV2 {
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 2, 5, 7};
        List<int[]> result = (findPairs(arr, 9));
        result.forEach(item -> System.out.println(Arrays.toString(item)));

    }

    public static List<int[]> findPairs(int[] nums, int target) {
        Map<Integer, Integer> indexMapping = new HashMap<>();
        Set<Integer> seen= new HashSet<>();
        List<int[]> result = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (indexMapping.containsKey(complement)) {
                int complementIndex = indexMapping.get(complement);
                if(!(seen.contains(complementIndex) || seen.contains(i))){
                    result.add(new int[]{complementIndex, i});
                    seen.add(complementIndex);
                    seen.add(i);
                }
            }else{
                indexMapping.put(nums[i], i);
            }
        }

        return result;
    }
}
