public class RotatedArr {

    public static int search(int arr[], int t, int si, int ei) {
        if (si > ei) {
            return -1;
        }

        int mid = si + (ei - si) / 2;

        // case found
        if (arr[mid] == t) {
            return mid;
        }

        // mid on L1
        if (arr[si] <= arr[mid]) {
            // case A
            if (arr[si] <= t && t <= arr[mid]) {
                return search(arr, t, si, mid - 1);
            } 
            // case B
            else {
                return search(arr, t, mid + 1, ei);
            }
        }
        // mid on L2
        else {
            // case C
            if (arr[mid] <= t && t <= arr[ei]) {
                return search(arr, t, mid + 1, ei);
            } 
            // case D
            else {
                return search(arr, t, si, mid - 1);
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        int tIdx = search(arr, target, 0, arr.length - 1);
        System.out.println(tIdx); // Output: 4
    }
}
