import java.util.*;

public class HeapSort {
    
    public static void heapify(int arr[],int i,int n){
        int left=2*i+1;
        int right=2*i+2;
        int maxIndex=i;

        if(left<n && arr[maxIndex]<arr[left]){
            maxIndex=left;
        }
        if(right<n && arr[maxIndex]<arr[right]){
            maxIndex=right;
        }

        if(maxIndex!=i){
            //swap
            int temp=arr[i];
            arr[i]=arr[maxIndex];
            arr[maxIndex]=temp;
            heapify(arr,maxIndex,n);

        }
    }

    public static void heapSort(int arr[]){
        // step 1 build the heap
        int n=arr.length;
        for(int i=n/2;i>=0;i--){
            heapify(arr,i,n);
        }

        // step 2 push the largest element to the end and reduce the heap size      
        for(int i=n-1;i>=0;i--){
            int temp=arr[0];
            arr[0]=arr[i];
            arr[i]=temp;
            heapify(arr,0,i);
        }
    }
    
    
    public static void main(String[] args) {
        int arr[]={1,2,4,5,3};
        heapSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
