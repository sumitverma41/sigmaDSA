package sigmaDSA;

import java.util.HashSet;

public class hashSetUnionIntersection {
    public static void main(String[] args) {
        int arr1[] = {4,7,3,7,7,2,5,7,8};
        int arr2[]= {4,2,6,7,3,6};

        //union

        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<arr1.length;i++){
            hs.add(arr1[i]);
        }
        for(int i=0;i<arr2.length;i++){
            hs.add(arr2[i]);
        }
        System.out.println("no. of element in union is "+hs.size());
        for(Integer i : hs){
            System.out.print(i+",");
        }

        hs.clear();
        System.out.println();
      //Intersection

        int count=0;
        for(int i=0;i<arr1.length;i++){
            hs.add(arr1[i]);
        }
        for(int i=0;i<arr2.length;i++){
            if(hs.contains(arr2[i])){
                System.out.print(arr2[i]+",");
                count++;
                hs.remove(arr2[i]);

            }
        }
        System.out.println();
        System.out.println("no. of element is intersection is "+count);

    }
}
