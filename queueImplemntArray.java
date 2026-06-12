package sigmaDSA;

import java.util.ArrayList;

public class queueImplemntArray {
     static class Queue{
       static int arr[];
       static int size;
       static int f;
       static int r;
      Queue(int n){
         arr = new int[n];
         r = -1;
         size = n;
         f=-1;
     }
     public static void enqueue(int data){
       if(r==size-1){  //for circular queue-->(r+1)%size==f
           System.out.println("queue is full");
           return;
       }
       //if adding first time
//       if(f==-1)f=0;  -->for circular queue
       r+=1;   //for circular queue--> (r+1)%size
       arr[r]=data;

      }
      public static int dequeue(){
          if(f==r){//for circular queue-->f==-1&&r==-1
              System.out.println("queue is empty");
              return -1;
          }
//          if(f==r){
//              f=-1;
//              r=-1;
//          }  -->for circular queue
          f+=1;  //for circular queue-->(f+1)%size+1
          int data = arr[f];

          return data;
      }
     }

    public static void main(String[] args) {
         Queue queue = new Queue(8);
        queue.enqueue(46);
        queue.enqueue(6);
        queue.enqueue(4);
        queue.enqueue(436);
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());

    }
}
