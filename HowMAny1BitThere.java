package sigmaDSA;

public class HowMAny1BitThere {
    public static int total1bit(int n){
        int count=0;
        while(n!=0){
            if((n&1)==1){
                count++;
            }
            n= n>>1;
        }
        return count;
    }
    public static void main(String[] args) {
        System.out.println("total 1 in binary is "+ total1bit(10));
    }
}
