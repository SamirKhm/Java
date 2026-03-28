
import java.util.ArrayList;
import java.util.Collections;

public class JobSequencing {
    
    public static class Job {
        int id; // 0(A), 1, 2, 3
        int deadline;
        int profit;

        public Job(int id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {
        int jobsInfo[][] = {
            {4, 20},
            {1, 10},
            {2, 40},
            {2, 30}
        };

        ArrayList<Job> jobs = new ArrayList<>();
        
        for (int i = 0; i < jobsInfo.length; i++) {
            jobs.add(new Job(i, jobsInfo[i][0], jobsInfo[i][1]));
        }

        Collections.sort(jobs, (a, b) -> b.profit - a.profit); // Sort by profit in descending order
        ArrayList<Integer> result = new ArrayList<>();
        int time = 0;
        for(int i=0;i<jobs.size();i++){
            Job curr= jobs.get(i);
            if(curr.deadline>time){
                result.add(curr.id);
                time++;
            }

        }
        System.out.println("Max jobs: "+result.size());
        for(int i=0;i<result.size();i++){
            System.out.print((char)(result.get(i)+'A')+" ");
        }
    }
}

