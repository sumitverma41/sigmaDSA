package sigmaDSA;

import java.util.Stack;

public class queueUsingTwoStack {
    static class queue{


    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>();
    public static void enqueue(int data){
        while(!s1.isEmpty()){

            s2.push(s1.pop());

        }
        s1.push(data);
        while(!s2.isEmpty()){
            s1.push(s2.pop());
        }
    }
    public static int dequeue(){
        if(s1.isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        int data = s1.pop();
        return data;
    }
    }
    public static void main(String[] args) {
        queue.enqueue(87);
        queue.enqueue(8);
        queue.enqueue(7);
        queue.enqueue(837);
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
    }
}
