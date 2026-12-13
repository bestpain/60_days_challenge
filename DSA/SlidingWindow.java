public class SlidingWindow {
    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        System.out.println(longestSubArray(arr, 7));
    }

    public static int longestSubArray(int[] nums, int target) {
        int left = 0;
        int maxLength = 0;
        int prevSum = nums[0];

        for (int right = left + 1; right < nums.length; right++) {
            prevSum = prevSum + nums[right];

            while (prevSum > target) {
                prevSum = prevSum - nums[left];
                left++;
            }

            maxLength = Math.max(maxLength, (right - left) + 1);
        }

        return maxLength;
    }
}
