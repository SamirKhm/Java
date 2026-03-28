public class Oops{

    public static void main(String[] args) {
        Pen p1=new Pen(); //created a pen object called p1
        p1.setColor("Blue");
        System.out.println(p1.color);  // dot operator
         p1.color="Yellow";
         System.out.println(p1.color);
    
        // BankAccount acc=new BankAccount();
        // acc.username="Samir";
        // acc.setPassword("123");

        }

}

class Pen{
    // prop + func

    String color;
    int tip;

    String getColor(){
        return this.color; // this - current object
    }

    void setColor(String newColor){
        this.color=newColor;

    }

    void setTip(int newTip){
        this.tip=newTip;
    }
}


// class BankAccount{
//     public String username;
//     private String password;

//     public void setPassword(String pass){
//         password=pass;
//     }
// }


// class Student{

// String name;
// String age;
// float cgpa;

// void calcPercentage(int phy,int che,int math){
//     cgpa=(phy+che+math)/3;
// }

// }

