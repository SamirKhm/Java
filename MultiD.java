import java.util.ArrayList;


public class MultiD {

    public static void main(String[] args) {
    //   ArrayList<ArrayList<Integer>> list=new ArrayList<>();   
    
    //     ArrayList<Integer> list1=new ArrayList<>();
    //     ArrayList<Integer> list2=new ArrayList<>();

    //     list.add(list1);
    //     list.add(list2);
    //     list1.add(1);
    //     list1.add(2);   
    //     list1.add(3);
    //     list2.add(4);
    //     list2.add(5);
    //     System.out.println(list);

    //     for(int i=0;i<list.size();i++){
    //         ArrayList<Integer> currList=list.get(i);
    //         System.out.println();
    //         for(int j=0;j<currList.size();j++){
    //             System.out.print(currList.get(j)+" ");
    //         }   
    //     }
    
        
        // Program
        ArrayList<ArrayList<Integer>> mainList=new ArrayList<>();
        ArrayList<Integer> subList1=new ArrayList<>();
        ArrayList<Integer> subList2=new ArrayList<>();
        ArrayList<Integer> subList3=new ArrayList<>();

        for(int i=1;i<=5;i++){
            subList1.add(i*1);
            subList2.add(i*2);
            subList3.add(i*3);
        }

        mainList.add(subList1);
        mainList.add(subList2);
        mainList.add(subList3);

        System.out.println(mainList);

    }

}
