
// boiler plate code - code which will be written everytime

public class JavaBasics{

    public static void main(String[] args) {
        System.out.print("Starting will Alpha Plus 6 course\nWelcome\n\n");
        int i,j;

        for(i=4;i>0;i--){
            for(j=0;j<i;j++){
               System.out.print("*"); 
            }
            System.out.print("\n");
        }

        byte b=4;
        char c='a';
        short s=512;
        int q=1000;
        float f=3.14f;
        double d=99.9954;

        double res=(f*b)-(d*s)+(q%c);
        System.out.println(res);

       



    }
}