import javax.lang.model.util.Elements;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// Coding Problem — Longest Subarray With At Most K Distinct Elements
public class SlidingWindowV2 {
    public static void main(String[] args) {
        System.out.println(LongestSubarrayWithAtMostKDistinctElements(new int[]{1, 2, 3, 2, 2}, 2));
    }

    public static int LongestSubarrayWithAtMostKDistinctElements(int[] arr, int target) {
        if(target == 0) return 0;
        Map<Integer, Integer> lastIndex = new HashMap<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < arr.length; right++) {
            int element = arr[right]; // 3
            System.out.println(lastIndex);
            if (lastIndex.size() == target && !lastIndex.containsKey(element)) {

                int itemToRemove = arr[left];
                int lastIndexOfElementToBeRemoved = lastIndex.get(itemToRemove);

                left = lastIndexOfElementToBeRemoved + 1;

                lastIndex.remove(itemToRemove);

            }

            lastIndex.put(element, right);
            maxLength = Math.max(maxLength, (right - left) +1);
        }

        return maxLength;
    }
}
