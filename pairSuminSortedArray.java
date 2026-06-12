package sigmaDSA;
//we have to find all possible pair which is equal to given target


//normal approach breute force -> find all pairs and find.here we have to apply nested loop;
//therefore time com -> n square;
import java.util.ArrayList;

public class pairSuminSortedArray {
    //two pointeer approach
    public static void pointerapp(ArrayList<Integer> arr,int target) {
        int st = 0;
        int lst = arr.size() - 1;
        int count = 0;
        while (st < lst) {
            if (arr.get(st) + arr.get(lst) == target) {
                System.out.println(arr.get(st) + "," + arr.get(lst));
                st++;
                lst--;
                count++;
            } else if (arr.get(st) + arr.get(lst) < target) {
                st++;
            } else {
                lst--;
            }
        }
        System.out.println("total count : "+count);
    }
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        System.out.println(list);
        pointerapp(list,10);



    }
}
