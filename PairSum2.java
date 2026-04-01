
import java.util.ArrayList;


    

public class PairSum2 {
    
    public static boolean pairSum2(ArrayList<Integer> list,int target){
        // brute force approach
            // for(int i=0;i<list.size();i++){
            //     for(int j=i+1;j<list.size();j++){
            //         if(list.get(i)+list.get(j)==target){
            //             return true;
            //         }
            //     }
            // }

        // two pointer approach
        int p=-1;
        for(int i=0;i<list.size();i++){
            if(list.get(i)>list.get((i+1))){
                p=i;
                break;
            }
        }
        int left = p+1;
        int right = p;
        while(left != right){
            int sum = list.get(left)+list.get(right);
            if(sum==target){
                return true;
            }else if(sum<target){
                left=(left+1)%list.size();
            }else{
                right=(right-1+list.size())%list.size();
            }
        }


        return false;
    }
    
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        int target = 16;
        System.out.println(pairSum2(list, target));
    }
}
