import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] input = new int[]{2, 3, 4, 8, 11};
        System.out.println(Arrays.toString(twoSumPointer(input, 6)));
    }

    public static int[] twoSumPointer(int[] input, int target) {
        int l = 0;
        int r = input.length - 1;
        while (l < r) {
            int sum = input[l] + input[r];
            if (sum == target) return new int[]{l, r};
            else if (sum < target) l++;
            else r--;
        }
        return new int[]{};
    }

    public static int[] twoSum(int[] input, int target) {
        Map<Integer, Integer> indexMapping = new HashMap<>();
        for (int i = 0; i < input.length; i++) {
            int complement = target - input[i];
            if (indexMapping.containsKey(complement)) {
                return new int[]{indexMapping.get(complement), i};
            } else {
                indexMapping.put(input[i], i);
            }
        }
        return new int[]{};
    }

    public static int[] twoSumBruteForce(int[] input, int target) {
        int left = 0;
        int right = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = i + 1; j < input.length; j++) {
                if (input[i] + input[j] == target) {
                    left = i;
                    right = j;
                }
            }
        }
        return new int[]{left, right};
    }
}
