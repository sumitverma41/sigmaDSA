package sigmaDSA;

import java.util.ArrayList;

public class MultiArrayList {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> biglist = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(5);
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(8);
        biglist.add(list);
        biglist.add(list2);
        for(int i = 0;i<biglist.size();i++){
            ArrayList<Integer> partlist = biglist.get(i);
            for(int j = 0;j<partlist.size();j++){
                System.out.print(partlist.get(j)+" ");
            }
            System.out.println();
        }
    }
}
