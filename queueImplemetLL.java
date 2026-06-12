package sigmaDSA;

public class queueImplemetLL {
    static class ll{
        int data;
        ll next;
        ll(int data){
          this.data =data;
          this.next= null;
        }

    }
    static class queue{
      static  ll head = null;
        public static void enqueue(int data){
            ll temp = new ll(data);
            if(head==null){
                head = temp;
            }
            else{

            temp.next = head;
            head = temp;
            }
        }
        public static int dequeue(){
            if(head==null){
                System.out.println("queue is empty");
                return -1;
            }
            if(head.next==null){
               int data =head.data;
               head = null;
                return data;
            }
            ll prev = null;
            ll temp = head;
            while(temp.next!=null){
                prev= temp;
                temp = temp.next;
            }
            int data = temp.data;
            prev.next = null;
            return data;
        }
    }

    public static void main(String[] args) {
        queue.enqueue(34);
        queue.enqueue(342);
        queue.enqueue(4);
        queue.enqueue(43);
        System.out.println(  queue.dequeue());
        System.out.println(  queue.dequeue());
        System.out.println(  queue.dequeue());
        System.out.println(  queue.dequeue());
        System.out.println(  queue.dequeue());
    }

}
