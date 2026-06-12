package sigmaDSA;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.*;

public class swapNoArrayList {
    public static void swap(ArrayList<Integer>arr,int idx1,int idx2){
        int temp = arr.get(idx1);
        arr.set(idx1,arr.get(idx2));
        arr.set(idx2,temp);
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(4);
        list.add(6);
        list.add(8);
        list.add(1);
        list.add(10);
        list.add(31);
        System.out.println(list);


        //swap index 2 and4

        swap(list,2,4);


        System.out.println(list);

        //to sort ArrayList we use collection class;
        //but first we have to import collections class;
        Collections.sort(list);
        System.out.println(list);
        //to sort in decending order
        Collections.sort(list, Collections.reverseOrder());
        //here second arg is comperator ki mera array kaise sort hoga;
        System.out.println(list);
    }
}
