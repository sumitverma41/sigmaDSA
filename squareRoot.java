package sigmaDSA;
import java.util.Scanner;
public class squareRoot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int no= 625;
        for(int i  = 1;i<no/2;i++){
            if(no/i==i){
                System.out.println("squrt  = "+i);
                break;
            }

        }
       int a = sc.nextInt();
        for(int i =1;i<=a;i++){
            for(int j = 1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println("\n");
        }





        char b = sc.next().charAt(0);
        for(char i ='A';i<=b;i++){
            for(char j = 'A';j<=i;j++){
                System.out.print(j);
            }
            System.out.println("\n");
        }

    }
}
