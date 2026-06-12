package sigmaDSA;

import java.util.PriorityQueue;

public class priorityQueueSlidingWindow {

    // Priority Queue mein store karne ke liye Pair class
    static class Pair implements Comparable<Pair> {
        int val;
        int idx;

        public Pair(int val, int idx) {
            this.val = val;
            this.idx = idx;
        }

        @Override
        public int compareTo(Pair java2) {
            // Descending order (Max-Heap) ke liye comparison
            return java2.val - this.val;
        }
    }

    public static void main(String[] args) {
        int arr[] = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3; // Window size
        int res[] = new int[arr.length - k + 1]; // Result array size: (n - k + 1)

        PriorityQueue<Pair> pq = new PriorityQueue<>();

        // 1st Window (Pehle k elements ko PQ mein insert karo)
        for (int i = 0; i < k; i++) {
            pq.add(new Pair(arr[i], i));
        }

        // Pehli window ka maximum result mein store karo
        res[0] = pq.peek().val;

        // Baaki ke windows ke liye loop
        for (int i = k; i < arr.length; i++) {
            // 1. Current element ko PQ mein add karo
            pq.add(new Pair(arr[i], i));

            // 2. Out of window elements ko remove karo
            // Agar top element ka index (i - k) ya usse chota hai, toh woh current window ka part nahi hai
            while (pq.size() > 0 && pq.peek().idx <= (i - k)) {
                pq.remove();
            }

            // 3. Current window ka maximum result array mein daalo
            res[i - k + 1] = pq.peek().val;
        }

        // Result ko print karne ke liye
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
        System.out.println();
    }
}