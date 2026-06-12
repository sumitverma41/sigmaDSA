package sigmaDSA;

public class stackLL {
    static class LL{
        int data;
        LL next;
        LL(int data){
         this.data = data;
         this.next = null;
        }
    }
    static class stack{
       static LL head = null;
       //push
        static void addEle(int data){
          LL newNode = new LL (data);
          if(head==null){
              head=newNode;
              return;
          }
          newNode.next = head;
          head = newNode;
        }
        //pop
        static int removeEle(){
            if(head==null){
                System.out.println("stack is empty");
                return -1;
            }
            if(head.next==null){
                int data = head.data;
                head=null;
                return data;
            }
            int data =head.data;
            head = head.next;
            return data;
        }
        static int peekEle(){
            if(head==null){
                System.out.println("stack is empty");
                return -1;
            }
            int data = head.data;
            return data;
        }
    }

    public static void main(String[] args) {
        stack s = new stack ();
        s.addEle(43);
        s.addEle(42);
        s.addEle(53);
        s.addEle(73);
        s.addEle(24);
        System.out.println(  s.removeEle());
        System.out.println(  s.removeEle());
        System.out.println(  s.removeEle());
        System.out.println(  s.removeEle());
        System.out.println(  s.removeEle());

        System.out.println(  s.peekEle());
        System.out.println(  s.peekEle());
    }

}
