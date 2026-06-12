package sigmaDSA;

public class LinkedListPalinn {
    public static class LinkedL{
        public  int data;
        public  LinkedL next;
        public  LinkedL (int data) {
            this.data = data;
            this.next = null;
        }

    }
    // Make head and tail instance fields (remove static) so each LinkedListPalinn object has its own list.
    public LinkedL head;
    public LinkedL tail;

    //creation
    // make createNode an instance method (remove static)
    public void createNode(int data){
        LinkedL newNode = new LinkedL(data);
        if(head == null){
             head = newNode;
             tail = newNode; // first node, tail points to it
        }
        else {
            // push at head
            newNode.next = head;
            head = newNode;
        }
    }

    //find mid node (left-middle for even length)
    public LinkedL findMidNode(LinkedL node){
     LinkedL slow = node;
     LinkedL fast = node.next;
     while(fast!=null && fast.next!= null){
          slow  = slow.next;
          fast  = fast.next.next;
        }
     return slow;
    }

    // reverse a list starting at `node`, return new head
    // does not modify any external pointers (caller should reattach if needed)
    public LinkedL reverseList(LinkedL node){
        LinkedL prev = null;
        LinkedL curr = node;
        LinkedL nxt;
        while(curr != null){
            nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }
        return prev; // head of reversed list
    }

    // NOTE: previous reverse2ndNode detached mid; replace usage with reverseList in checkPallin
    // check Palindrome: reverse second half, compare, then restore second half
    public boolean checkPallin(LinkedL node){
        if(node==null || node.next==null){
            return true;
        }
        // find left-middle
        LinkedL mid = findMidNode(node);
        if(mid.next == null) return true; // no second half

        // reverse second half (starting at mid.next) and get its head
        LinkedL secondHead = reverseList(mid.next);

        // compare first half and reversed second half
        LinkedL p1 = node;
        LinkedL p2 = secondHead;
        boolean palindrome = true;
        while(p2 != null){
            if(p1.data != p2.data){
                palindrome = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }

        // restore original list by reversing the second half again and reattaching
        mid.next = reverseList(secondHead);

        return palindrome;
    }

    // traverse: print nodes then a single "null" at end
    public void traverse(LinkedL node){
        if(node == null){
            System.out.print("null");
            return;
        }
        LinkedListPalinn.LinkedL temp = node;
        while(temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("null");
    }

    public void zigzag(LinkedL node){
       LinkedL fhalf = node;
       LinkedL mid = findMidNode(node);
       LinkedL shalf= reverseList(mid.next);
       mid.next = null;
       while(fhalf!= null&&shalf!=null){
           LinkedL temp1 = fhalf.next;
           LinkedL temp2 = shalf.next;
           fhalf.next = shalf;
           fhalf = temp1;

           shalf.next = fhalf;
           shalf=temp2;

           fhalf = temp1;
           shalf = temp2;
       }

    }

    public static void main(String[] args) {
        // Create two independent lists by using two different objects
        LinkedListPalinn ll  = new LinkedListPalinn();
        LinkedListPalinn lll  = new LinkedListPalinn();

        // Build first list (push at head)
        ll.createNode(39);
        ll.createNode(84);
        ll.createNode(39);
        ll.createNode(84);
        ll.createNode(39);

        // Traverse and check palindrome on ll
        ll.traverse(ll.head);
        System.out.println();
        System.out.println(ll.checkPallin(ll.head)); // checkPallin now restores list

        // Build a second independent list in lll
        lll.createNode(6);
        lll.createNode(5);
        lll.createNode(4);
        lll.createNode(3);
        lll.createNode(2);
        lll.createNode(1);

        System.out.println(ll.checkPallin(ll.head)); // safe to call multiple times
       lll.zigzag(lll.head);
        // Traverse the first list again (tail should not be lost)
        lll.traverse(lll.head);

    }
}
