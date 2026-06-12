package sigmaDSA;

import java.util.ArrayList;

public class HeapAddElement {
    static class Heap{
       ArrayList<Integer>arr = new ArrayList<>();

        public  void add (int data){
            arr.add(data);

            int x = arr.size()-1;
            int par = (x-1)/2;

            while(x>0&&arr.get(x)<arr.get(par)){    //O(logn)
                int temp = arr.get(x);
                arr.set(x,arr.get(par));
                arr.set(par,temp);

                x= par;
                par = (x-1)/2;
            }
        }

        private void heapifyminheap(int i){
          int left = 2*i+1;
          int right = 2*i+2;
          int minIdx = i;

          if(left<arr.size()&&arr.get(minIdx)>arr.get(left)){
              minIdx = left;
            }
          if(right<arr.size()&&arr.get(minIdx)>arr.get(right)){
              minIdx = right;
          }

          if(minIdx!=i){

          int temp = arr.get(i);
          arr.set(i,arr.get(minIdx));
          arr.set(minIdx,temp);

          heapifyminheap(minIdx);
          }

        }

        public int remove(int idx){
            int temp = arr.get(idx);
            arr.set(idx,arr.get(arr.size()-1));
            arr.set(arr.size()-1,temp);

          int data=   arr.remove(arr.size()-1);

             heapifyminheap(idx);
             return data;
        }

        public void heapifymaxheap(int i,int size){
            int maxIdx = i;
            int left = 2*i +1;
            int right = 2*i +2;

            if(left<size&&arr.get(maxIdx)<arr.get(left)){
                maxIdx = left;
            }
            if(right<size&&arr.get(maxIdx)<arr.get(right)){
                maxIdx = right;
            }

            if(i!=maxIdx){
                int temp = arr.get (i);
                arr.set(i,arr.get(maxIdx));
                arr.set(maxIdx,temp);
                heapifymaxheap(maxIdx,size);
            }

        }
        public void heapSort(){
           int size = arr.size()-1;
           for(int i=arr.size()/2-1;i>=0;i--){

           heapifymaxheap(i,arr.size());
           }
           while(size!=0){
               int temp = arr.get(0);
               arr.set(0,arr.get(size));
               arr.set(size,temp);
               heapifymaxheap(0,size);
               size--;
           }

        }
    }

    public static void main(String[] args) {
        Heap hp = new Heap();

        hp.add(0);
        hp.add(1);
        hp.add(2);
        hp.add(3);
        hp.add(4);
        hp.add(5);
        hp.add(6);
        hp.add(7);
        hp.add(8);
//        System.out.println(hp.remove(2));
//        hp.add(2);
//        System.out.println(hp.remove(3));

//        while(!hp.arr.isEmpty()){
//            System.out.println(hp.remove(0));
//        }

        hp.heapSort();
        for(int i=0;i<hp.arr.size();i++){
            System.out.println(hp.arr.get(i));
        }

    }
}
