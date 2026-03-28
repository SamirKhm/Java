public class Sudoku {

    public static boolean sudokuSolver(int sudoku[][],int i,int j){

        //base case

        //recursion
        int newRow=i,newCol=j+1;

        if(j+1==9){
            newRow=i+1;
            newCol=0;
        }

        for(int digit=1;digit<=9;digit++){
            if(isSafe(sudoku,i,j,digit)){
                sudoku[i][j]=digit;
                sudokuSolver(sudoku, newRow, newCol)
            }
        }

    }


    public static void main(String[] args) {
        int sudoku[][]={
            {0,0,8,0,0,0,0,0,0},
            {4,9,0,1,5,7,0,0,2},
            {1,8,5,0,6,0,0,2,0},
            {0,0,0,0,2,0,0,6,0},
            {9,6,0,4,0,5,3,0,0},
            {0,3,0,0,7,2,0,0,4},
            {0,4,9,0,3,0,0,5,7},
            {0,4,9,0,3,0,0,5,7},
            {8,2,7,0,0,9,0,1,3}
        };


    }

}
