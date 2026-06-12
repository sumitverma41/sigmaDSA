package sigmaDSA;

public class fastExpoByBit {
    public static int fastexpo(int n,int pow){
        int res =1;
        while(pow!=0){
            if((pow&1)!=0){
                res*=n;
            }
            n=n*n;
           pow= pow>>1;
        }
//isme timecomplaxity only log(pow) hoga;
return res;
    }
    public static void main(String[] args) {
        System.out.println(fastexpo(3,4));
    }
}
