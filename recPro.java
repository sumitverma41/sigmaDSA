package sigmaDSA;

public class recPro {
    public static int nt(int no ,int term){

        if(no ==0){
            return term;
        }

        if(no%10>=no/10){
            no-=(no%10);
            term++;

        }
        else{
            no-=(no/10);
            term++;
        }
        return nt(no,term);
    }
    public static void main(String[] args) {
        System.out.println(nt(18,0));
    }
}
