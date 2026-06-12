package sigmaDSA;

import java.util.*;


public class priorityQueue {
    public static void main(String[] args) {
        PriorityQueue<Integer>pq = new PriorityQueue<>();  //priority is for less no
//      PriorityQueue<Integer>pq = new PriorityQueue<>(Comparator.reverseOrder());  //priority is for       more no
        pq.add(45);   // O(logn);
        pq.add(55);
        pq.add(35);
        pq.add(75);
        pq.add(25);

        while(!pq.isEmpty()){
            System.out.println(pq.peek());
            pq.remove();
        }



    }
}
