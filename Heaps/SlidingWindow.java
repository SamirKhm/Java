import java.util.PriorityQueue;

public class SlidingWindow {
    
    static class Pair implements Comparable<Pair>{
        int value;
        int index;
        public Pair(int value,int index){
            this.value=value;
            this.index=index;
        }

        @Override
        public int compareTo(Pair other) {

            // ascending order
            // return this.value - other.value; // Compare based on value in ascending order
            return other.value - this.value; // Compare based on value in descending order
        }
    }
    
    public static void main(String[] args) {
        int arr[]={1,3,-1,-3,5,3,6,7};
        int k=3; //size of the sliding window
        int res[]=new int[arr.length-k+1]; // Result array to store the maximum of each sliding window
    
        PriorityQueue<Pair> pq=new PriorityQueue<>();

        // 1st window
        for(int i=0;i<k;i++){
            pq.add(new Pair(arr[i],i)); // Add the first k elements to the priority queue
        }

        // Store the maximum of the first window
        res[0]=pq.peek().value; // The maximum of the first window is at the top of the priority queue

        // Process the remaining windows
        for(int i=k;i<arr.length;i++){
            // Remove elements that are out of the current window
            while(!pq.isEmpty() && pq.peek().index<=i-k){
                pq.remove(); // Remove elements that are out of the current window
            }
            // Add the new element to the priority queue
            pq.add(new Pair(arr[i],i)); // Add the new element to the priority queue
            // Store the maximum of the current window
            res[i-k+1]=pq.peek().value; // The maximum of the current window is at the top of the priority queue
        }
        for(int i=0;i<res.length;i++){
            System.out.print(res[i]+" "); // Print the maximum of each sliding window
        }
    }

}
