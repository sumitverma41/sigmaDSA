package sigmaDSA;
import java.util.Scanner;
public class reverseNo {
    public static void main(String[] args) {
        int no = 10899;
        int dig =0;
        int cno = no;
        int rev=0;
        while(cno>0){
         dig++;

         cno/=10;
        }
        System.out.println(dig);
        cno=no;
       while(cno>0){
           int ndi = cno%10;
         for(int  j =0;j<dig-1;j++){
         ndi= ndi*10;

         }

         rev+=ndi;
         cno/=10;
         dig--;
        }

        System.out.println(rev);





//                int noo = 10899;
//                int revv = 0;
//                while(noo > 0) {
//                    revv = revv * 10 + noo % 10;
//                    noo /= 10;
//                }
//                System.out.println(revv);

//          SECOND AND OPTIMIZE CODE;





        Scanner sc = new Scanner(System.in);
        while(true){
            int print = sc.nextInt();
            if(print%10==0){
                System.out.println("multiple of 10");
                break;
            }
            else{
                System.out.println("not multiple of 10");
            }
        }



    }
}
