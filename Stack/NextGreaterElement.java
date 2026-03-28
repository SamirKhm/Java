import java.util.Stack; 
public class NextGreaterElement {
    
    public static void main(String[] args) {
        int arr[]={6,8,0,1,3};
        Stack<Integer>s=new Stack<>();
        int nextGreater[]=new int[arr.length];

        for(int i=arr.length-1;i>=0;i--){
            //while
            while(s.isEmpty()==false && arr[i]>=arr[s.peek()]){
                s.pop();
            }

            // if-else
            if(s.isEmpty()){
                nextGreater[i]=-1;
        }
            else{
                nextGreater[i]=arr[s.peek()];
            }
            //push
            s.push(i);
        }

        //print
        for(int i=0;i<nextGreater.length;i++){
            System.out.print(nextGreater[i]+" ");
        }

        // next greater right
        
        //next greater left -> for(int i=0;i<arr.length;i++) just change the loop 

        // next smaller right -> just change the condition in 
        // while loop to arr[i]<=arr[s.peek()]
        
        // next smaller left -> for(int i=0;i<arr.length;i++) just change the loop 
        // and condition in while loop to arr[i]<=arr[s.peek()]
    }

    

}
