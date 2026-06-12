package sigmaDSA;
//note static method ke ke andar ham sirf static property ko hi call lga skte hai
//for Ex;
//public class Demo {
//    int a = 10;              // non-static (instance variable)
//    static int b = 20;       // static variable
//
//    void showA() {           // non-static method
//        System.out.println(a);
//    }
//
//    static void showB() {    // static method
//        System.out.println(b);
//    }
//
//    static void test() {
//        // ✅ ye chalega (static → static)
//        showB();
//        System.out.println(b);
//
//        // ❌ ye direct nahi chalega (static → non-static)
//        // showA();
//        // System.out.println(a);
//
//        // ✅ lekin object bana ke call kar sakte ho
//        Demo d = new Demo();
//        d.showA();
//        System.out.println(d.a);
//    }
//
//    public static void main(String[] args) {
//        test();
//    }
//}

public class LinkedListCreation {
    public static class node {
        public  int data;
        public node next;

        public node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static int size=0;
    public static node head;
    public static node tail;

    //Add first
    public void addFirst(int data){
        //step1 --->creation of node;
        node newNode = new node(data);
        // step 2-->check if there is no node initially;
        if(head == null){
            head = tail = newNode;
            size=1;
            return;
        }
        //step3--->point next of newnode to head; or link node to haed
        newNode.next=head;
        size++;
        //step4--->change position of head;
        head = newNode;
    }

    //addLast
    public void addLast(int data){
        node newNode = new node(data);
        if(head == null){
            head = tail = newNode;
            size=1;
            return;
        }
      tail.next = newNode;
        size++;
        tail=newNode;
    }
    //add Middle
    public void addMiddle(int idx,int data){
        int count=0;
        node newNode = new node(data);
        node temp = head;
        if(idx==0){
            addFirst(data);
            return;
        }
        while(count !=idx-1){
            temp=temp.next;

            count++;
        }
        newNode.next = temp.next;
        size++;
        temp.next = newNode;
    }

//    Remove first
    public int removeFirst(){
        if(size==0){
            System.out.println("Empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
         int data = head.data;
         head=tail=null;
         size=0;
         return data;
        }
        int data = head.data;
        head = head.next;
        size--;
        return data;

    }
    //Remove Last
    public int removeLast(){
        if(size==0){
            System.out.println("empty");
            return Integer.MIN_VALUE;
        }
        else if(size==1){
            int data = head.data;
            head=tail=null;
            size=0;
            return data;
        }
        node temp = head;
        int data = tail.data;
       for(int i=0;i<size-2;i++){
           temp = temp.next;
       }
       temp.next=null;
       tail = temp;
       size--;
        return data;
    }
    //Iterative search is easy you can do it by appling while loop
    public int recurSearch(node temp,int tar){
        if(temp ==null){
            return -1;
        }
        if(temp.data == tar){
            return 0;
        }
        int idx = recurSearch(temp.next,tar);
        if(idx==-1){
            return -1;
        }
        return idx+1;

    }

public void reverse(){
        //tail convert to head and head further convert to tail with prev;
    tail=head;
        node curr=tail;
        node prev=null;
        node next;
        while(curr!=null){
           next = curr.next;
           curr.next = prev;
           prev = curr;
           curr = next;
        }
        head = prev;
}

public void removeNth(int idx){
        node prevtemp = head;
        node nxttemp = head.next;
       for(int i =0;i<idx-1;i++){
           prevtemp = nxttemp;
           nxttemp = prevtemp.next;
       }
       prevtemp.next =nxttemp.next;

}

   public void traverse(){
       node temp =head;
       while(temp!=null){
           System.out.print(temp.data+"->");
           if(temp.next==null) System.out.print("null");
           temp=temp.next;

       }
   }


    public static void main(String[] args) {
LinkedListCreation ll = new LinkedListCreation();
//manually creation ;
//        ll.head =new node(1);
//        ll.head.next =new node(2);
//        ll.tail =new node(100);
//       ll.head.next.next =tail;
//        ll.tail.next = null;
        //creation by method
        ll.addFirst(0);
        ll.addFirst(3);
        ll.addFirst(5);
        ll.addFirst(9);
        ll.addLast(10);
  ll.addMiddle(2,700);
        System.out.println(size);
     //print all nodes
       ll.traverse();
        System.out.println("\n"+ll.removeFirst());
       ll.traverse();
        System.out.println(size);
        System.out.println(   ll.removeLast());
        ll.traverse();
        System.out.println(size);
        System.out.println(ll.recurSearch(head,700));
        ll.reverse();
        ll.traverse();
        ll.removeNth(1);
        System.out.println();
        ll.traverse();
    }
}