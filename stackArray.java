package sigmaDSA;

import java.util.ArrayList;

public class stackArray {
    static class stack{
        static  ArrayList<Integer> arr = new ArrayList<>();
  public static boolean isEmpty(){
      return arr.size()==0;
  }
  //push
  public static void addEle(int data){
      arr.add(data);
  }
  //pop
    public static int removeEle(){
      if(isEmpty()){
          return -1;
      }
      int data = arr.removeLast();
      return data;
  }
  //peek
        public static int peekEle(){
            if(isEmpty()){
                return -1;
            }
      int data = arr.get(arr.size()-1);
      return data;
      //it doesn'tremove data ,only show it;
        }
    }


    public static void main(String[] args) {
        stack s = new stack();
s.addEle(4);
        s.addEle(41);
        s.addEle(443);
        stack.addEle(465);//can also do it coz stack class is static
        s.addEle(43);
        System.out.println(s.removeEle());
        System.out.println(s.removeEle());
        System.out.println(s.removeEle());
        System.out.println(s.peekEle());
        System.out.println(s.peekEle());



    }
}
