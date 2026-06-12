package sigmaDSA;

public class start {
    public static void main(String[] args) {
        System.out.println("helloWorld");
        int a = 1;
        String b = "sum";
        System.out.println(a+b);


        int take = 5;
        int c = 1;
        int d  = 0;
        while(c<=5){
            d = d+c;
            c++;
        }
        System.out.println(d);



        int check= 15;
        int  prime = 2;
        if(check>prime) {
            while (check > prime) {

                if (check % prime == 0) {

                    System.out.println("not prime");
                    break;
                }
                prime++;
            }
        }
       if(check<=prime){
           System.out.println("prime");
       }

    }
    
}


