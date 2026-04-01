public class InterfaceDemo {
    
    public static void main(String[] args) {
        Queen q=new Queen();
                
    }

}

interface ChessPlayer{
    void moves(); // public 

}

class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("up , down , left , right , diagonal");
    }
}

class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("up , down , left , right");
    }
}

class King implements ChessPlayer{
    public void moves(){
        System.out.println("up , down , left , right by 1 step");
    }
}