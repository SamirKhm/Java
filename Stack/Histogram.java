import java.util.Stack;

public class Histogram {
    
    public static void maxArea(int arr[]){
        int maxArea=0;
        int nsr[]=new int[arr.length]; // next smaller right
        int nsl[]=new int[arr.length];

        
        // next smaller right
        Stack<Integer> s=new Stack<>();
        for(int i=arr.length-1;i>=0;i--){
            while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsr[i]=arr.length;
            } else {
                nsr[i]=s.peek();
            }
            s.push(i);
        }
        
        // next smaller left
        s.clear();
        for(int i=0;i<arr.length;i++){
            while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i]=-1;
            } else {
                nsl[i]=s.peek();
            }
            s.push(i);
        }

        // current area = (right - left - 1) * height of the bar
        for(int i=0;i<arr.length;i++){
            int width = nsr[i] - nsl[i] - 1;
            int area = width * arr[i];
            maxArea = Math.max(maxArea, area);
        }
        System.out.println("Maximum area in the histogram is: " + maxArea);
    }
    
    public static void main(String[] args) {
        int arr[]={2,1,5,6,2,3}; // height of the bars 
        maxArea(arr);
        }
}
