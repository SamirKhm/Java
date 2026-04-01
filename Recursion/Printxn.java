public class Printxn {
    
// public static int pow(int x,int n){
//     if(n==0){
//         return 1;
//     }

//     // int xnm1=pow(x,n-1);
//     // int xn=x*xnm1;
//     // return xn;

//     return x*pow(x,n-1);

// }

public static int optimizedPow(int x,int n){  // O (log n)
if(n==0){
    return 1;
}

    // int halfPowSq=optimizedPow(x, n/2)*optimizedPow(x, n/2);
    
    int r=optimizedPow(x, n/2);
    int halfPowSq=r*r;
    // n is odd
    if(n%2!=0){
        halfPowSq=x*halfPowSq;
    }
    return halfPowSq;
}

public static void main(String[] args) {
    int x=2;
    int n=5;
    // System.out.println(pow(x,n));
    System.out.println(optimizedPow(x, n));
}

}
