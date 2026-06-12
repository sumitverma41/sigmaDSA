package sigmaDSA;

import java.util.ArrayList;

public class greedyActivitySelection {
    public static void main(String[] args) {
        //question--> we have to find max no. of activity i can do through the time
        //note:> if i am doing one activity then i can't do other
        //like here activity one startfrom 1 end with 2,2nd activity start from 3 and end at 4 then we can finish 1st and can do 2nd activity
        //therefore if we count it then we got that we can do max of 4 activity through time;
        int start[]={1,3,0,5,8,5};
        int end[]= {2,4,6,7,9,9};
        //first we have to sort endTime
        int count=1;
        int j=0;
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
      for(int i=1;i<start.length;i++){


          if(end[j]<=start[i]){

              count++;
arr.add(i+1);
              j=i;
          }
        }
        System.out.println(count);
        System.out.println("Activity that can i do is");
        System.out.println(arr);
    }
}
