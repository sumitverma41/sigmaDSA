package sigmaDSA;

public class powOf2ByBit {
    public static void power(int n){
        //properties if no. is power of 2 then its and with its previous no. will be 0;
        if((n&n-1)==0){
            System.out.println("it is power of 2.");
        }
        else{
            System.out.println("it is not power of 2");
        }
    }
    public static void main(String[] args) {
        power(7);
    }
}
