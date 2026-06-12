package sigmaDSA;
//for 4 * n  base and 4*1 tile
public class tilingProb {
    public static int tiling(int n ){
        if(n==1||n==0||n==2||n==3){
            return 1;
        }
        int ver = tiling(n-1);
        int hor = tiling(n-4);
        return ver+hor;
    }
    public static void main(String[] args) {
        System.out.println(tiling(4));
    }

}
