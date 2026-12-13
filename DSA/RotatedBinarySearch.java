public class RotatedBinarySearch {
    public static void main(String[] args) {
        int[] input = {4, 5, 6, 7, 0, 1, 2};
        int[] input2 = {31, 1, 4, 9, 15, 25};

        System.out.println(binarySearch(input2, 1));
    }

    public static int rotatedBinarySearch(int[] arr, int target, int left, int right) {
        if (left > right) return -1;

        int mid = left + (right - left) / 2;
        int midElement = arr[mid];

        if (arr[left] == target) return left;
        if (midElement == target) return mid;

        if (arr[left] <= midElement ) {
            // left half is sorted

            if (target >= arr[left] && target <= midElement) {
                return rotatedBinarySearch(arr, target, left, mid - 1);
            } else {
                return rotatedBinarySearch(arr, target, mid + 1, right);
            }

        } else {
            // right half is sorted

            if (target >= midElement && target <= arr[right]) {
                return rotatedBinarySearch(arr, target, mid + 1, right);
            } else {
                return rotatedBinarySearch(arr, target, left, mid - 1);
            }
        }
    }

    public static int binarySearch(int[] arr, int target) {
        return rotatedBinarySearch(arr, target, 0, arr.length - 1);
    }
}
