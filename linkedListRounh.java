package sigmaDSA;

public class linkedListRounh {
    public class node{
        int data;
        node next;
        public node(int data){
            this.data = data;
            this.next = null;
        }

    }
    public node head;
    public node tail;


    public static void traverse(node hea){
        node temp =hea;
        while(temp!=null){
            System.out.print(temp.data+"->");
            if(temp.next==null) System.out.print("null");
            temp=temp.next;

        }
    }

    public static void main(String[] args) {
        linkedListRounh ll = new linkedListRounh();
        ll.head  = ll.new node(1);
        ll.tail = ll.new node(2);
        ll.head.next = ll.tail;
        ll.tail.next = null;

        linkedListRounh lll = new linkedListRounh();
        lll.head  = lll.new node(4);
        lll.tail = lll.new node(7);
        lll.head.next = lll.tail;
        lll.tail.next = null;

        traverse(ll.head);

    }
}
