import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int[] input = new int[]{1, 3, 5, 7, 9, 12, 15, 20, 66};
        System.out.println(binarySearch(input, 11));
    }

    public static int binarySearch(int[] input, int target) {
        return binarySearch(input, target, 0, input.length - 1);
    }

    private static int binarySearch(int[] input, int target, int left, int right) {
        if (left > right) return -1;
        int middleIndex = left + (right - left) / 2; // 4
        int middleValue = input[middleIndex]; // 9

        if (middleValue == target) { //
            return middleIndex;
        } else {
            if (middleValue > target) { //left, middle-1
                return binarySearch(input, target, left, middleIndex - 1);
            } else {
                return binarySearch(input, target, middleIndex + 1, right);
            }
        }
    }
}
