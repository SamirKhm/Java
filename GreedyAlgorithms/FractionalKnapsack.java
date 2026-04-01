import java.util.Arrays;
import java.util.Comparator;

public class FractionalKnapsack {
    
    public static double getMaxValue(int[] weights,int[] values,int capacity){

        double ratio[][] = new double[values.length][2];

        //0th column will store the index and 1st column will store the ratio of value/weight
        for(int i=0;i<values.length;i++){
            ratio[i][0] = i;
            ratio[i][1] = (double)values[i]/weights[i];
        }

        //sort the ratio array in descending order based on the ratio value
        Arrays.sort(ratio,Comparator.comparingDouble(o->o[1]));

        int capacityLeft = capacity;
        double totalValue = 0.0;

        for(int i=ratio.length-1;i>=0;i--){
            int idx = (int)ratio[i][0];
            if(capacityLeft == 0){
                break;
            }
            else if(capacityLeft>=weights[idx]){
                totalValue += values[idx];
                capacityLeft -= weights[idx];
            }
            else{
                totalValue += ratio[i][1]*capacityLeft;
                capacityLeft = 0;
            }
        }
        return totalValue;
    

    }
    public static void main(String[] args) {
        int[] weights = {10, 20, 30};
        int[] values = {60, 100, 120};
        int capacity = 50;

        double maxValue = getMaxValue(weights, values, capacity);
        System.out.println("Maximum value in Knapsack = " + maxValue);
    }

}
