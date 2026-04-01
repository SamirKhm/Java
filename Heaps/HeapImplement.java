import java.util.Comparator;
import java.util.PriorityQueue;

public class HeapImplement{

    static class Student implements Comparable<Student>{
        String name;
        int rank;
        public Student(String name, int rank){
            this.name=name;
            this.rank=rank;
        }

        // override the compareTo method to define the natural ordering of Student objects based on their rank
        @Override
        public int compareTo(Student s){
            return this.rank - s.rank; // This will sort the students in ascending order of their rank (lower rank means higher priority)
        }
    }

    
    
    public static void main(String[] args){
        PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder()); // This creates a max-heap by using a custom comparator that reverses the natural ordering of the elements
        PriorityQueue<Student> studentPQ=new PriorityQueue<>(); // This will use the natural ordering defined by the compareTo method in the Student class
        studentPQ.add(new Student("Alice", 2));
        studentPQ.add(new Student("Bob", 1));
        studentPQ.add(new Student("Charlie", 3));
        studentPQ.add(new Student("David", 1));

        while(!studentPQ.isEmpty()){
            Student s=studentPQ.poll(); // This will print the students in order of their rank (Bob and David will come first because they have the same rank, followed by Alice and then Charlie)
            System.out.println(s.name + " with rank " + s.rank);
        }
        
        pq.add(5);
        pq.add(2);
        pq.add(1);
        // ascending order -> 1, 2, 5
        // descending order -> 5, 2, 1 using reverse order comparator

        while(!pq.isEmpty()){
            System.out.println(pq.poll());      // This will print the elements in sorted order (1, 2, 5) because PriorityQueue is a min-heap by default
            // poll -> removes and returns the head of the queue (the smallest element in this case)
        }
        
    }

}