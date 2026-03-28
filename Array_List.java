
import java.util.ArrayList;
import java.util.Collections;


public class Array_List {
    
    public static void main(String[] args) {
        // String , Boolean , Integer
        // ClassName objectName=new Classname();

        ArrayList<Integer> list1=new ArrayList<>();
        ArrayList<String> list2=new ArrayList<>();
        ArrayList<Boolean> list3=new ArrayList<>();

        // Basic Operations

        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        System.out.println(list1);
        int ele=list1.get(2);
        System.out.println(ele);
        list1.remove(3);
        System.out.println(list1);
        list1.set(2, 4);
        System.out.println(list1);
        System.out.println(list1.contains(4));
        list1.add(3,5);
        System.out.println(list1);

        System.out.println(list1.size());

        //Print AL

        for(int i=0;i<list1.size();i++){
            System.out.print(list1.get(i)+" ");
        }
        System.out.println("");
        
        //Reverse print
        for(int i=list1.size()-1;i>=0;i--){
            System.out.print(list1.get(i)+" ");
        }

        System.out.println("");
    
        // Find max

        int max=Integer.MIN_VALUE;
        for(int i=0;i<list1.size();i++){
            if(list1.get(i)>max){
                max=list1.get(i);
            }
            // max=Math.max(max,list.get(i))
        }

        System.out.println("Max element is : "+max);
        
         // Swap two numbers

           int idx1=1;
           int idx2=3;
        System.out.println("Before swapping");
        System.out.println(list1);
        
           swap(list1,idx1,idx2);


        // Sorting AL
        ArrayList<Integer> list4=new ArrayList<>();
        list4.add(6);
        list4.add(1);
        list4.add(5);
        list4.add(7);
        list4.add(8);
        list4.add(2);
        Collections.sort(list4);  //ascending
        System.out.println(list4);

        Collections.sort(list4,Collections.reverseOrder());
        System.out.println(list4);
        
    }

    public static void swap(ArrayList<Integer> list,int idx1,int idx2){
        int temp=list.get(idx1);
        list.set(idx1,list.get(idx2));
        list.set(idx2,temp);

        System.out.println("After swapping");
        System.out.println(list);
        


    }

}
