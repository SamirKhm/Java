
public class getLargestString {

    public static String getLargestString(String arr[]) {
        String largest = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(largest) > 0) {
                largest = arr[i];
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        String arr[]={"abc","bcd","c"};
        System.out.println(getLargestString(arr));
    }

}
