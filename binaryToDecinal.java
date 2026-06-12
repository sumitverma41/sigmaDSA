package sigmaDSA;
import java.util.*;
public class binaryToDecinal {
  public static void binToDec(int d){
      double dec=0;
      int pow=0;
      while(d>0){
          dec= dec+(Math.pow(2,pow))*(d%10);
          pow++;
          d/=10;
      }
      System.out.println(dec);
  }


  public static void decToBin(int d){

      int bin=0;
      int pow = 0;
      while(d>0){
        bin = bin+ d%2*((int)Math.pow(10,pow));
        d/=2;
        pow++;
      }

      System.out.println(bin);
  }

    public static void main(String[] args) {
    binToDec(1010000111);
    decToBin(11);
    }
}
