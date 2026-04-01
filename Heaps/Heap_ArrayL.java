import java.lang.reflect.Array;
import java.util.*;
public class Heap_ArrayL {

    static class Heap{
        ArrayList<Integer> arr=new ArrayList<>();

public void add(int data){
    arr.add(data);
    int x = arr.size() - 1;
    int parent = (x - 1) / 2;

    while (x > 0 && arr.get(x) < arr.get(parent)) {
        // swap
        int temp = arr.get(x);
        arr.set(x, arr.get(parent));
        arr.set(parent, temp);

        // IMPORTANT UPDATE
        x = parent;
        parent = (x - 1) / 2;
    }
}
        public int peek(){
            return arr.get(0); // The peek method returns the element at the root of the heap, which is the smallest element in a min-heap
        }

        private void heapify(int i){
            int left =2*i+1;
            int right=2*i+2;
            int minIndex=i;

            if(left<arr.size() && arr.get(minIndex)>arr.get(left)){
                minIndex=left;
            }
            if(right<arr.size() && arr.get(minIndex)>arr.get(right)){
                minIndex=right;
            }

            if(minIndex!=i){
                //swap
                int temp=arr.get(i);
                arr.set(i, arr.get(minIndex));
                arr.set(minIndex, temp);
                heapify(minIndex);

            }
        }


        public int remove(){
            int data=arr.get(0); // Store the root element to return later

            //step 1: swap the root element with the last element in the heap
            int temp=arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);
            
            //step 2: remove the last element (which is now the root element)
            arr.remove(arr.size()-1); // Remove the last element (which is now the root element)
            
            //step 3: heapify down from the root to restore the heap property
            heapify(0);
            return data; // Return the original root element (the smallest element in the heap)
        }

    }

    public static void main(String[] args) {
        Heap h=new Heap();
        h.add(5);
        h.add(3);
        h.add(8);
        h.add(1);

        // while(!h.arr.isEmpty()){
        //     System.out.println(h.remove()); // This will print the elements in sorted order (1, 3, 5, 8) because we are removing the smallest element from the heap each time
        // }
        System.out.println(h.arr); // This will print the internal array representation of the heap after adding the elements
        System.out.println(h.peek()); // This will print the smallest element in the heap
    
        System.out.println(h.remove()); // This will remove and print the smallest element in the heap
        System.out.println(h.arr); // This will print the internal array representation of the heap after
    }

    // To convert to maxHeap
    // 1. Change the comparison in the add method to arr.get(x) > arr.get(parent) to maintain the max-heap property (where the parent is greater than its children).
    // 2. Change the comparison in the heapify method to arr.get(minIndex)
    
}
