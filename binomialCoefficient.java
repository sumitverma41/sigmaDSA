package sigmaDSA;

public class binomialCoefficient {
    public static void bc(int n ,int r){
        int num =1;
        int den =1;
        for(int i =n ; i>r;i--){
            num*=i;
        }
        for(int j = n-r;j>1;j--){
            den*=j;
        }
        System.out.println("binomial coefficient is "+num/den);
    }

    public static void main(String[] args) {
        bc(10,2);
    }
}
