package sigmaDSA;

public class factorial {
    public static void factorial(int a){
       int result=1;
        while(a>1){
            result*=a;
            a--;
        }
        System.out.println(result);
    }

    public static void main(String[] args) {
        factorial(5);
    }
}
