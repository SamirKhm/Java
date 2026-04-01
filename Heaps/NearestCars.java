import java.util.*;

public class NearestCars {
    
    static class Point implements Comparable<Point>{
        int x;
        int y;
        int distanceSquared; // We can use distance squared to avoid unnecessary square root calculations
        public Point(int x,int y,int distanceSquared){
            this.x=x;
            this.y=y;
            this.distanceSquared=distanceSquared; // Calculate distance squared from the origin
        }

        @Override
        public int compareTo(Point other) {
            return this.distanceSquared - other.distanceSquared; // Compare based on distance squared
        }

    }

    public static void main(String[] args) {
        int[][] points = {{3, 3}, {5, -1}, {-2, 4}};
        int k = 2;
        PriorityQueue<Point> pq = new PriorityQueue<>();
        ;
        for (int[] point : points) {
            int distanceSquared = point[0] * point[0] + point[1] * point[1]; // Calculate distance squared from the origin
            pq.add(new Point(point[0], point[1], distanceSquared));
        }

        //nearest k points
        for (int i = 0; i < k; i++) {
            System.out.println("Nearest Car " + (i + 1) + ": (" + pq.peek().x + ", " + pq.peek().y + ")");
            pq.remove(); // Remove the nearest point from the priority queue

        
    }

}
}
