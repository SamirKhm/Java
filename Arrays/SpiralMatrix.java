public class SpiralMatrix {
    
public static void spiralMatrix(int arr[][]){
    int n=arr.length;
    int m=arr[0].length;
    int startRow=0;
    int startCol=0;
    int endRow=n-1;
    int endCol=m-1;

    while(startRow<=endRow && startCol<=endCol){
        //top
        // sr -> constant
        // sc -> ec
        for(int j=startCol;j<=endCol;j++){
            System.out.print(arr[startRow][j]+" ");
        }

        //right
        //sr+1 -> er
        // er -> constant
        for(int i=startRow+1;i<=endRow;i++){
            System.out.print(arr[i][endCol]+" ");
        }

        //bottom
        //ec - 1 ->sc
        //er -> constant
        for(int j=endCol-1;j>=startCol;j--){
            if(startRow == endRow){ // repeat value printing
                break;
            }
            System.out.print(arr[endRow][j]+" ");
        }


        // left
        // sc -> constant
        // er - 1 -> sr+1 
        for(int i=endRow-1;i>=startRow+1;i--){
            if(startCol == endCol){ //repeat value printing
                break;
            }
            System.out.print(arr[i][startCol]+" ");
        }
    
    startRow++;
    endRow--;
    startCol++;
    endCol--;
    }
    System.out.println();

}

public static void main(String args[]){
    int arr[][]={{1,2,3,4},
                 {5,6,7,8},
                 {9,10,11,12},
                 {13,14,15,16}};
    spiralMatrix(arr);
    
}

}
