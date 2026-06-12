package sigmaDSA;

import java.util.LinkedList;
import java.util.Queue;

public class queueInterleaveTwoHalves {
    static Queue<Integer>qu = new LinkedList<>();
    public static void interleave(Queue<Integer>q){
        int half = q.size()/2;
        while(half!=0){
            qu.add(q.remove());
            half--;
        }
        while(!qu.isEmpty()){
            q.add(qu.remove());
            q.add(q.remove());
        }
        while(!q.isEmpty()){
            System.out.print(q.remove()+" ");
        }


    }

    public static void main(String[] args) {
        Queue<Integer>q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        interleave(q);
    }
}
