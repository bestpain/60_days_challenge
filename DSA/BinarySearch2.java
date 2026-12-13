public class BinarySearch2 {
    public static void main(String[] args) {
        int[] input = {1, 2, 4, 6, 8, 10, 14, 18};
        System.out.println(binarySearchSmaller(input, 1));
    }

    public static int binarySearchSmaller(int[] arr, int target) {
//        int index = binarySearch(arr, target, 0, arr.length-1);

        int result = binarySearchLowerBound(arr, target, 0, arr.length - 1);
        if(result != -1) return result;

        return -1;
    }

    public static int binarySearch(int[] arr, int target, int left, int right) {
        if(left > right ) return -1;

        int mid = ((right - left) / 2) + left;
        int element = arr[mid];
        if (element == target) return mid;


        if (target < element) {
            return binarySearch(arr, target, left, mid - 1);
        } else {
            return binarySearch(arr, target, mid + 1, right);
        }
    }

    public static int binarySearchLowerBound(int[] arr, int target, int left, int right){

        if(left > right) return -1;

        // Target is <= first element
        if (left == 0 && target <= arr[left]) {
            return arr[left];
        }

        // We have narrowed down to one element
        if (left == right) {
            return arr[left] >= target ? arr[left] : -1;
        }

        int mid = (right - left) / 2 + left;
        int midElement = arr[mid];

        if( target <= midElement && target > arr[mid - 1] ) return midElement;

        if(target < midElement){
            return binarySearchLowerBound(arr, target, left , mid - 1);
        }else{
            return binarySearchLowerBound(arr, target, mid+1 , right);
        }
    }
}
