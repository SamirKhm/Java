public class Patterns {
    
public static void floyd(int totalRows) {
      int num = 1;

      for(int i = 1; i <= totalRows; ++i) {
         for(int j = 1; j <= i; ++j) {
            System.out.print(num + " ");
            ++num;
         }

         System.out.println();
      }
      System.out.println();

   }

   public static void InvertedRotatedHalfPyramid(int totalRows){
        for(int i=1;i<=totalRows;i++){
            for(int j=1;j<=totalRows-i;j++){
                System.out.print(" ");
                }
            for(int j=1;j<=i;j++){
                System.out.print("*");
                }
            
            System.err.println();
        }
        System.out.println();
    }

    public static void InvertedHalfPyramidNumbers(int totalRows){
        for(int i=1;i<=totalRows;i++){
            for(int j=1;j<=totalRows-i+1;j++){
                System.out.print(j);
            }
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void hollowRect(int totalRows, int totalCols) {

        for (int i = 1; i <= totalRows; i++) {
            for (int j = 1; j <= totalCols; j++) {
                if (i == 1 || i == totalRows || j == 1 || j == totalCols) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // <-- Corrected here
        }
        System.out.println();

    }


    public static void triangle01(int totalRows){
            for(int i=0;i<=totalRows;i++){
                for(int j=1;j<=i;j++){
                    if((i+j)%2==0){
                        System.out.print(1+" ");
                    }
                    else{
                        System.out.print(0+" ");
                    }
                }
                System.out.println();
            }   
        }

        public static void butterfly(int totalRows){
            for(int i=1 ; i<=totalRows ; i++){
                for(int j=1;j<=i;j++){
                    System.out.print("*");
                }
                for(int j=1;j<=2*(totalRows-i);j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=i;j++){
                     System.out.print("*");
                }
                System.out.println();
            }
            for(int i=totalRows ; i>=1 ; i--){
                for(int j=1;j<=i;j++){
                    System.out.print("*");
                }
                for(int j=1;j<=2*(totalRows-i);j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=i;j++){
                     System.out.print("*");
                }
                System.out.println();
            }
        }

        public static void rhombus(int totalRows){
            for(int i=1;i<=totalRows;i++){
                for(int j=1;j<=totalRows-i;j++){
                    System.out.print(" ");
                }
                for(int j=1;j<=totalRows;j++) { 
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        public static void hollowRhombus(int totalRows) {

        for(int i=1;i<=totalRows;i++){
            
                //spaces
                for(int j=1;j<=totalRows-i;j++){
                    System.out.print(" ");
                }
                //hollow rect

                for(int j=1;j<=totalRows;j++){
                    if(i==1 || i==totalRows || j==1 || j== totalRows){
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                }
                
                System.out.println();
            }

    }

    public static void diamond(int totalRows){
        for(int i=1;i<=totalRows;i++){
             for(int j=1;j<=totalRows-i;j++){
                System.out.print(" ");
             }
             for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
             }
             System.out.println();
        }
        for(int i=totalRows;i>=1;i--){
             for(int j=1;j<=totalRows-i;j++){
                System.out.print(" ");
             }
             for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
             }
             System.out.println();
        }
    }


    public static void main(String[] args) {
    // floyd(5, 5);
    // InvertedHalfPyramidNumbers(5);
    // InvertedRotatedHalfPyramid(4);  
    // hollowRect(4);
    // triangle01(5);
    // butterfly(4);
    // rhombus(6);
    // hollowRhombus(5);
    diamond(4);
}

}
