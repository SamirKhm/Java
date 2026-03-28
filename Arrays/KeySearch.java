import java.util.Scanner;

public class KeySearch {
    
    public static void keySearch(int arr[][],int key){

    //  int row=0;
    //  int col=arr.length-1;
     
    //  while(row < arr.length && col>=0){
    //     if(arr[row][col]==key){
    //         System.out.println("Found key at "+row+","+col);
    //         break;
    //     }
    //     else if (key < arr[row][col]) {
    //         col--;
    //     }
    //     else{
    //         row++;
    //     }
    //  }
    //  if(row >= arr.length || col<0){
    //     System.out.println("Key not found");
    //  }

    int row=arr.length-1;
    int col=0;

    while(row >=0 && col < arr[0].length){
        if(arr[row][col]==key){
            System.out.println("Found key at "+row+","+col);
            break;
        }
        else if(key < arr[row][col]){
            row--;
        }
        else{
            col++;
        }
    }
    if(row < 0 || col>arr[0].length){
        System.out.println("Key not found");
     }

    }

    public static void main(String[] args) {
        
        int arr[][]={
            {10,20,30,40},
            {15,25,35,45},
            {27,29,37,48},
            {32,33,39,50}
        };

        Scanner sc=new Scanner(System.in);
        int key=sc.nextInt();
        keySearch(arr,key);

    }

}
