import java.util.*;

public class ActivitySelection { //O(n) 
    
    public static void main(String[] args) {
        int start[] = {1, 3, 0, 5, 8, 5};
        int end[] = {2, 4, 6, 7, 9, 9};

        // sorting according to end time

        int activities[][]= new int[start.length][3];

        for(int i=0;i<start.length;i++){
            activities[i][0]=i; // index of the activity
            activities[i][1]=start[i]; // start time
            activities[i][2]=end[i]; // end time
        }
        // lamda function - shorter way to write comparator
        // Comparator.comparingDouble(o-> o[2]) - sort according to end time
        // o is the activity array, o[2] is the end time of the activity
        Arrays.sort(activities,Comparator.comparingDouble(o-> o[2]));




        // end time basis sorted
        int maxAct=0;
        ArrayList<Integer> ans = new ArrayList<>();
        
        // 1st activity is always selected        
        maxAct=1;
        ans.add(activities[0][0]); // add index of the activity
        int lastEnd=activities[0][2]; // end time of the last selected activity

        for(int i=1;i<end.length;i++){
            if(activities[i][1]>= lastEnd){
                // select the activity
                maxAct++;
                ans.add(activities[i][0]);
                lastEnd=activities[i][2];
            }
        }
        System.out.println("Max activities: "+maxAct);
        System.out.println("Activities selected: "+ans);



    }
}
