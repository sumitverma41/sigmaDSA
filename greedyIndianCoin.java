package sigmaDSA;
//here we have to find min no. of coin require for our value;
import java.util.Scanner;

public class greedyIndianCoin {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int coins[] ={1,2,5,10,20,50,100,500,2000};
        System.out.println("Enter your Amount");
        int val = sc.nextInt();
        int temp =val;
       int count=0;
       int tcount=0;
       int point = coins.length-1;
        while(temp!=0){
            if(temp/coins[point]==0){
                point--;
            }
            else{
                count+= temp/coins[point];
                tcount+= count;
                temp=temp%coins[point];
                System.out.println(coins[point]+" X "+count);
                count=0;
            }
        }
        System.out.println("min no. of currency require to its change is "+ tcount);
    }
}
