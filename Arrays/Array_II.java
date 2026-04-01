public class Array_II {
    
    public static void bruteForce(int[] arr) {
        int currSum=0;
        int maxSum=Integer.MIN_VALUE;
    
        for(int i=0; i<arr.length; i++){
            //to find the start index
            int start=i;
            for(int j=i; j<arr.length; j++){
                // to find the end index
                currSum=0;
                int end=j;
                for(int k=start; k<=end; k++){
                    //make sub array
                    // subarray sum
                    currSum+=arr[k];
                    
                }
                System.out.print(currSum+" ");
                if(maxSum<currSum){
                    maxSum=currSum;
                }
            }
            System.out.println();
        }
        System.out.println("Max Sum is "+maxSum);
    }

    public static void prefixSum(int[] arr){
        
        int prefix[]=new int[arr.length];
        prefix[0]=arr[0];
        int currSum=0;
        int maxSum=0;
        //calculate prefix array
        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }

        for(int i=0; i<arr.length; i++){
            int start=i;
            for(int j=i; j<prefix.length; j++){
                int end=j;
                currSum=(start==0)?
                prefix[end]
                :
                prefix[end]-prefix[start-1];
                if(maxSum<currSum){
                    maxSum=currSum;
                }

            }
        
        }
        System.out.println("Max Sum is "+maxSum);
    }

    public static void Kadanes_Algo(int[] arr) {
        int maxSum = Integer.MIN_VALUE; // To handle all negative numbers
        int currSum = 0;
        boolean allNegative = true; // Flag to check if all numbers are negative
        int maxElement = arr[0];    // Maximum element for all-negative case

        // First loop: check if all numbers are negative
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) {
                allNegative = false;
                break; // Found a non-negative number, no need to continue
            }
            if (arr[i] > maxElement) {
                maxElement = arr[i]; // Update maximum element
            }
        }

        // If all numbers are negative
        if (allNegative) {
            System.out.println("Max Sum is " + maxElement);
            return;
        }

        // If there is at least one non-negative number
        for (int i = 0; i < arr.length; i++) {
            currSum += arr[i];
            if (currSum < 0) {
                currSum = 0; // Reset current sum if it becomes negative
            }
            maxSum = Math.max(currSum, maxSum); // Update max sum
        }

        System.out.println("Max Sum is " + maxSum);
    }

    public static void main(String args[]){
    int[] arr = {-1,-2,-3,0,-7,-1};
    // bruteForce(arr);        
    // prefixSum(arr);
    Kadanes_Algo(arr);
    // -2,-3,4,-1,-2,1,5,-3
}
}
