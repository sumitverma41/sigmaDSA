package sigmaDSA;

public class typeCastConv {
    public static void main(String[] args) {
        //TYPE CONVERSION
//        byte>short>int>float>long>double
        char  ch = 'a';
        int a  = ch;
        System.out.println(a);
//        TYPE CAST
     int marks = (int)(99.99f);
     //OR
        float rs = 80.87f;
        int b = (int)rs;
        System.out.println(marks+b);
//TYPE PROMOTION
//        JAVA AUTOMETICALLY CONVERT A VARIABLE HAVE A DATA OF BYTE ,SHORT,CHAR INTO INT IF WE USING it INSIDE AN EXPRESSION . EXAMPLE
       char  ab  ='a';
       char c = 'c';
       int f  = 5;
       int exp = c-ab+f;
        System.out.println(exp);
 
    }
}
