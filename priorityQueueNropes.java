package sigmaDSA;

import java.util.PriorityQueue;

public class priorityQueueNropes {
    public static void main(String[] args) {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int arr[] = {4,2,4,5,3,2,6};
    for(int i=0;i<arr.length;i++){
        pq.add(arr[i]);
    }
    int totalCost=0;
    while(pq.size()>1){
        int a  = pq.remove();
        int b=pq.remove();
        int cost = a+b;
        totalCost+=cost;
        pq.add(cost);
    }
        System.out.println("min cost is "+ totalCost);

    }


}
