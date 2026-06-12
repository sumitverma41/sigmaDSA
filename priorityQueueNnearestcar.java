package sigmaDSA;
import java.util.PriorityQueue;

public class priorityQueueNnearestcar {

    // Car ki coordinates aur distance store karne ke liye custom class
    static class Point implements Comparable<Point> {   //aise hi class ke objects ko sort krte hai yha dist ke basis pr sort hai
        int x;
        int y;
        int distSq;

        public Point(int x, int y, int distSq) {
            this.x = x;
            this.y = y;
            this.distSq = distSq;
        }

        // Min-Heap maintain karne ke liye compareTo override kiya (Choti distance pehle aayegi)
        @Override
        public int compareTo(Point p2) {
            return this.distSq - p2.distSq;
        }

        // Output format sahi karne ke liye toString override kiya (Optional par achha hai)
        @Override
        public String toString() {
            return "(" + x + ", " + y + ") with dist^2 = " + distSq;
        }
    }

    public static void main(String args[]) {
        // Cars ki coordinates array (X, Y)
        int pts[][] = {{3, 3}, {5, -1}, {-2, 4}};
        int k = 2; // Hamein sabse paas wali 2 cars chahiye

        // By default, Java ki PriorityQueue ek Min-Heap hoti hai
        PriorityQueue<Point> pq = new PriorityQueue<>();

        // Har car ki distance nikal kar heap mein add karo
        for(int i = 0; i < pts.length; i++) {
            // Distance formula: x^2 + y^2
            int distSq = pts[i][0] * pts[i][0] + pts[i][1] * pts[i][1];
            pq.add(new Point(pts[i][0], pts[i][1], distSq));
        }

        // Nearest K cars ko print karo
        System.out.println("Nearest " + k + " cars are:");
        for(int i = 0; i < k; i++) {
            // pq.remove() hamesha sabse choti distance wali car pehle nikalega
            System.out.println("C" + i + " -> " + pq.remove());
        }
    }
}