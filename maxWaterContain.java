package sigmaDSA;

public class maxWaterContain {
    public static void main(String[] args) {
        int arr[]={1,8,6,2,5,4,8,3,7};


        //bruteforce or normal approach
        //time com = n square
        int area = Integer.MIN_VALUE;
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                int minh = Integer.min(arr[i],arr[j]);
                area =Integer.max(area,minh*(j-i));

            }
        }
        System.out.println(area);

        //two pointer approach;
        //time complxity = n
        int area2 = 0;
        int length=0;
        int st = 0;
        int lst = arr.length-1;
        int height;
        while(st<lst){
            length =lst-st;
            height =Integer.min(arr[st],arr[lst]);
            if(arr[st]<arr[lst]){
                st++;
            }
            else{
                lst--;
            }

            area2 = Integer.max(area2,length*height);
        }
        System.out.println(area2);
    }
}
